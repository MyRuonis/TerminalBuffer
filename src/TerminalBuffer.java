public class TerminalBuffer {
    private int scrollback_size;
    private int screen_size;
    private int width;

    public TerminalBuffer(int screen_height, int screen_width, int scrollback_height) {
        screen_size = screen_height;
        width = screen_width;
        scrollback_size = scrollback_height;
    }

    public TerminalBuffer(int screen_height, int screen_width) {
        this(screen_height, screen_width, 20);
    }
}
