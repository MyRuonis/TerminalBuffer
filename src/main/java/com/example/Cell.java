package com.example;
public class Cell {
    public char character;
    public short foreground_color;
    public short background_color;

    public boolean bold;
    public boolean italic;
    public boolean underline;

    public Cell(Cell a) {
        character = a.character;
        foreground_color = a.foreground_color;
        background_color = a.background_color;
        bold = a.bold;
        italic = a.italic;
        underline = a.underline;
    }

    public Cell(char character, Cell a) {
        this.character = character;
        foreground_color = a.foreground_color;
        background_color = a.background_color;
        bold = a.bold;
        italic = a.italic;
        underline = a.underline;
    }

    public Cell() {
        character = ' ';
        foreground_color = 0;
        background_color = 0;
        bold = false;
        italic = false;
        underline = false;
    }
}
