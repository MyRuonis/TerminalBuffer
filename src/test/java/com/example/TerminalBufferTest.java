package com.example;

import org.junit.Test;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotEquals;

public class TerminalBufferTest {
    @Test
    public void testIntializeTerminal() {
        TerminalBuffer tb = new TerminalBuffer(5, 8);
        assertNotEquals(tb, null);
    }

    // Expecting the same text + a space as a placeholder for where the cursor would be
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
}
