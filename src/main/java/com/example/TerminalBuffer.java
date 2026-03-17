package com.example;
import java.util.ArrayList;

public class TerminalBuffer {
    private int scrollback_height;
    private int screen_height;
    private int width;
    
    private ArrayList<ArrayList<Cell>> scrollback;
    private ArrayList<ArrayList<Cell>> screen;

    private int pos_x = 0;
    private int pos_y = 0;

    private Cell template;

    public TerminalBuffer(int screen_height, int screen_width, int scrollback_height) {
        this.screen_height = screen_height;
        this.width = screen_width;
        this.scrollback_height = scrollback_height;

        screen = new ArrayList<>();
        scrollback = new ArrayList<>();
        template = new Cell();

        screen.add(new ArrayList<Cell>());
        screen.get(0).add(template);
    }

    public TerminalBuffer(int screen_height, int screen_width) {
        this(screen_height, screen_width, 20);
    }

    public void SetBold(boolean value) {
        template.bold = value;
    }

    public void SetItalic(boolean value) {
        template.italic = value;
    }

    public void SetUnderline(boolean value) {
        template.underline = value;
    }

    public void SetBGColor(short clr) {
        template.background_color = clr;
    }

    public void SetFGColor(short clr) {
        template.foreground_color = clr;
    }

    public int GetCursorColumn() {
        return pos_x;
    }

    public int GetCursorRow() {
        return pos_y;
    }

    public void MoveCursorUp() {
        if (pos_y - 1 >= 0 && !screen.isEmpty()) {
            --pos_y;
        }

        if (pos_x >= screen.get(pos_y).size()) {
            pos_x = screen.get(pos_y).size() - 1;
        }
    }

    public void MoveCursorDown() {
        if (pos_y + 1 < screen.size()) {
            ++pos_y;
        }

        if (pos_x >= screen.get(pos_y).size()) {
            pos_x = screen.get(pos_y).size() - 1;
        }
    }

    public void MoveCursorLeft() {
        if (pos_x > 0) {
            --pos_x;
        } else if (pos_y > 0) {
            --pos_y;
            pos_x = screen.get(pos_y).size() - 1;
        }
    }

    public void MoveCursorRight() {
        if (screen.get(pos_y).size() > pos_x + 1) {
            ++pos_x;
        } else if (screen.size() > pos_y + 1) {
            ++pos_y;
            pos_x = 0;
        }
    }

    public void WriteText(char character) {
        screen.get(pos_y).set(pos_x, new Cell(character, template));
        ++pos_x;

        if(pos_x == width) {
            ++pos_y;
            pos_x = 0;
            if (screen.size() == pos_y) {
                screen.add(new ArrayList<Cell>());
            }
        }

        if (screen.get(pos_y).size() == pos_x) {
            screen.get(pos_y).add(template);
        }

        RefreshBuffers();
    }

    public void WriteText(String line) {
        for (char ch : line.toCharArray()) {
            WriteText(ch);
        }
    }

    public void InsertText(char character) {
        Cell old = screen.get(pos_y).get(pos_x);
        screen.get(pos_y).set(pos_x, new Cell(character, template));
        
        int at_x = pos_x, at_y = pos_y;
        while (true) {
            ++at_x;
            if(at_x >= width) {
                at_x = 0;
                ++at_y;
            }
            
            if(screen.size() == at_y) {
                screen.add(new ArrayList<>());
            }
            if(screen.get(at_y).size() == at_x) {
                screen.get(at_y).add(old);
                break;
            }

            Cell out = screen.get(at_y).get(at_x);
            screen.get(at_y).set(at_x, old);
            old = out;
        }

        ++pos_x;
        if(pos_x == width) {
            pos_x = 0;
            ++pos_y;
        }

        RefreshBuffers();
    }

    public void InsertText(String line) {
        for (char ch : line.toCharArray()) {
            InsertText(ch);
        }
    }

    public void FillCusor(char character) {
        do {
            if (screen.get(pos_y).size() == pos_x) {
                screen.get(pos_y).add(new Cell(character, template));
            } else {
                screen.get(pos_y).set(pos_x, new Cell(character, template));
            }

            ++pos_x;
        } while(pos_x != width);

        pos_x = 0;
        ++pos_y;
        if (screen.size() == pos_y) {
            screen.add(new ArrayList<>());
            screen.get(pos_y).add(new Cell(template));
        }

        RefreshBuffers();
    }

    public void FillLast() {
        screen.add(new ArrayList<>());
        for(int i = 0; i < width; ++i) {
            screen.getLast().add(new Cell(' ', template));
        }

        RefreshBuffers();
    }

    public void ClearScreen() {
        screen.clear();

        screen.add(new ArrayList<Cell>());
        screen.get(0).add(template);

        pos_x = pos_y = 0;
    }

    public void ClearAll() {
        scrollback.clear();
        ClearScreen();
    }

    public void RefreshBuffers() {
        while (screen.size() > screen_height) {
            scrollback.add(screen.get(0));
            screen.remove(0);
            --pos_y;
        }

        while(pos_y < 0)
            ++pos_y;

        while (scrollback.size() > scrollback_height) {
            scrollback.remove(0);
        }
    }

    public Cell GetCellScreen(int x, int y) {
        if (y < 0 || x < 0 || y >= screen.size() || x >= screen.get(y).size()) {
            return new Cell();
        }

        return screen.get(y).get(x);
    }

    public Cell GetCellScrollback(int x, int y) {
        if (y < 0 || x < 0 || y >= scrollback.size() || x >= scrollback.get(y).size()) {
            return new Cell();
        }

        return scrollback.get(y).get(x);
    }

    public String GetLineScreen(int y) {
        if (y < 0 || y >= screen.size()) {
            return "";
        }

        String out = "";
        for (int x = 0; x < screen.get(y).size(); ++x) {
            out += screen.get(y).get(x).character;
        }
        return out;
    }

    public String GetLineScrollback(int y) {
        if (y < 0 || y >= scrollback.size()) {
            return "";
        }

        String out = "";
        for (int x = 0; x < scrollback.get(y).size(); ++x) {
            out += scrollback.get(y).get(x).character;
        }
        return out;
    }

    public String GetScreen() {
        String out = "";
        for(int y = 0; y < screen.size(); ++y) {
            for (int x = 0; x < screen.get(y).size(); ++x) {
                out += screen.get(y).get(x).character;
            }
            
            if (y + 1 != screen.size())
                out += '\n';
        }
        return out;
    }

    public String GetAllText() {
        String out = "";
        for(int y = 0; y < scrollback.size(); ++y) {
            for (int x = 0; x < scrollback.get(y).size(); ++x) {
                out += scrollback.get(y).get(x).character;
            }
            out += '\n';
        }

        return out + GetScreen();
    }
}
