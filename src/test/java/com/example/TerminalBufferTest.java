package com.example;

import org.junit.Test;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertTrue;

public class TerminalBufferTest {
    // In cases where cursor position is important expecting the text + a space as a placeholder for where the cursor would be

    @Test
    public void testIntializeTerminal() {
        TerminalBuffer tb = new TerminalBuffer(5, 8);
        assertNotEquals(tb, null);
    }

    @Test
    public void testWriteCharacter() {
        TerminalBuffer tb = new TerminalBuffer(10, 8);
        char ch = 'a';
        tb.WriteText(ch);
        assertEquals(ch + " ", tb.GetScreen());
    }

    @Test
    public void testWriteText() {
        TerminalBuffer tb = new TerminalBuffer(10, 8);
        String text = "blabla";
        tb.WriteText(text);
        assertEquals(text + " ", tb.GetScreen());
    }

    @Test
    public void testWriteTextWrapping() {
        TerminalBuffer tb = new TerminalBuffer(10, 8);
        String text = "blablabla";
        tb.WriteText(text);
        assertEquals("blablabl\na ", tb.GetScreen());
    }

    @Test
    public void testInsertCharacterEmpty() {
        TerminalBuffer tb = new TerminalBuffer(10, 8);
        char ch = 'a';
        tb.InsertText(ch);
        assertEquals(ch + " ", tb.GetScreen());
    }

    @Test
    public void testInsertCharacter() {
        TerminalBuffer tb = new TerminalBuffer(10, 8);
        String text1 = "111", text2 = "2";
        tb.WriteText(text1);
        tb.MoveCursorLeft();
        tb.InsertText(text2.charAt(0));
        assertEquals("1121 ", tb.GetScreen());
    }

    @Test
    public void testInsertTextEmpty() {
        TerminalBuffer tb = new TerminalBuffer(10, 8);
        String text = "blablabla";
        tb.InsertText(text);
        assertEquals("blablabl\na ", tb.GetScreen());
    }

    @Test
    public void testInsertText() {
        TerminalBuffer tb = new TerminalBuffer(10, 8);
        String text1 = "111", text2 = "222";
        tb.WriteText(text1);
        tb.MoveCursorLeft();
        tb.InsertText(text2);
        assertEquals("112221 ", tb.GetScreen());
    }

    @Test
    public void testInsertTextWrapping() {
        TerminalBuffer tb = new TerminalBuffer(10, 8);
        String text1 = "11111", text2 = "22222";
        tb.WriteText(text1);
        tb.MoveCursorLeft();
        tb.InsertText(text2);
        assertEquals("11112222\n21 ", tb.GetScreen());
    }

    @Test
    public void testFillLineEmpty() {
        TerminalBuffer tb = new TerminalBuffer(10, 8);
        tb.FillCusor(' ');
        assertEquals("        \n ", tb.GetScreen());
    }

    @Test
    public void testFillLine() {
        TerminalBuffer tb = new TerminalBuffer(10, 8);
        String text = "1111";
        tb.WriteText(text);
        tb.FillCusor(' ');
        assertEquals(text + "    \n ", tb.GetScreen());
    }

    @Test
    public void testFillLineMultipleLines() {
        TerminalBuffer tb = new TerminalBuffer(10, 8);
        String text = "1111111111";
        tb.WriteText(text);
        tb.FillCusor(' ');
        assertEquals("11111111\n11      \n ", tb.GetScreen());
    }

    @Test
    public void testEmptyLineEmpty() {
        TerminalBuffer tb = new TerminalBuffer(10, 8);
        tb.FillLast();
        assertEquals(" \n        ", tb.GetScreen());
    }

    @Test
    public void testEmptyLine() {
        TerminalBuffer tb = new TerminalBuffer(10, 8);
        String text = "111";
        tb.WriteText(text);
        tb.FillLast();
        assertEquals("111 \n        ", tb.GetScreen());
    }

    @Test
    public void testClearScreenEmpty() {
        TerminalBuffer tb = new TerminalBuffer(10, 8);
        tb.ClearScreen();
        assertEquals(" ", tb.GetScreen());
    }

    @Test
    public void testClearScreen() {
        TerminalBuffer tb = new TerminalBuffer(10, 8);
        tb.WriteText("123123");
        tb.FillCusor(' ');
        tb.WriteText("456");
        tb.FillLast();
        tb.ClearScreen();
        assertEquals(" ", tb.GetScreen());
    }

    @Test
    public void testClearAll_1() {
        TerminalBuffer tb = new TerminalBuffer(10, 8);
        for (int i = 0; i < 16; ++i) {
            tb.FillLast();
        }

        tb.ClearAll();
        assertEquals(" ", tb.GetAllText());
    }

    @Test
    public void testClearAll_2() {
        TerminalBuffer tb = new TerminalBuffer(10, 8);
        for (int i = 0; i < 16; ++i) {
            tb.WriteText("12345678");
        }

        tb.ClearAll();
        assertEquals(" ", tb.GetAllText());
    }

    @Test
    public void testCharacterAtPos_1() {
        TerminalBuffer tb = new TerminalBuffer(10, 8);
        tb.WriteText("12345678");
        assertEquals('5', tb.GetCellScreen(4, 0).character);
    }

    @Test
    public void testCharacterAtPos_2() {
        TerminalBuffer tb = new TerminalBuffer(10, 8);
        tb.WriteText("12345678");
        tb.WriteText("12345678");
        tb.WriteText("12345678");
        tb.WriteText("12345678");
        assertEquals('2', tb.GetCellScreen(1, 3).character);
    }

    @Test
    public void testAttributesPos() {
        TerminalBuffer tb = new TerminalBuffer(10, 8);
        
        tb.SetItalic(true);
        tb.SetBold(false);
        tb.SetUnderline(true);
        tb.SetBGColor((short) 2);
        tb.SetFGColor((short) 5);
        tb.WriteText("12345678");
        tb.WriteText("12345678");

        assertEquals(true, tb.GetCellScreen(1, 1).italic);
        assertEquals(false, tb.GetCellScreen(2, 1).bold);
        assertEquals(true, tb.GetCellScreen(3, 1).underline);
        assertEquals((short) 2, tb.GetCellScreen(4, 1).background_color);
        assertEquals((short) 5, tb.GetCellScreen(5, 1).foreground_color);
    }

    @Test
    public void testGetLine() {
        TerminalBuffer tb = new TerminalBuffer(10, 8);

        tb.WriteText("12345678");
        tb.WriteText("12345678");
        tb.WriteText("12345678");
        tb.WriteText("12345678");

        assertEquals("12345678", tb.GetLineScreen(2));
    }

    // Out of bounds
    @Test
    public void testOOBGetCellScreen() {
        TerminalBuffer tb = new TerminalBuffer(10, 8);

        tb.WriteText("12345678");
        tb.WriteText("12345678");
        tb.WriteText("12345678");
        tb.WriteText("12345678");

        assertTrue(new Cell().equals(tb.GetCellScreen(9, 10)));
    }

    // Out of bounds
    @Test
    public void testOOBGetCellScrollback() {
        TerminalBuffer tb = new TerminalBuffer(2, 8);

        tb.WriteText("12345678");
        tb.WriteText("12345678");
        tb.WriteText("12345678");
        tb.WriteText("12345678");

        assertTrue(new Cell().equals(tb.GetCellScrollback(9, 10)));
    }
}
