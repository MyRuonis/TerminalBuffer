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

        template = new Cell();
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
    }

    public void MoveCursorDown() {
        if (pos_y + 1 < screen.size()) {
            ++pos_y;
        }
    }

    public void MoveCursorLeft() {
        if (pos_x > 0) {
            --pos_x;
        } else if (pos_y > 0) {
            --pos_y;
            pos_x = screen.get(pos_y).size();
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
}
