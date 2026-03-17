## How it works

Well the main architectural choice here was having traditional arrays as buffers.
This is not the most optimal implementation, but the most simple one, and just in case some crazy guy asks for a random access within a buffer, it is possible to respond in O(1) time.
However rapid text input is slower than of linked lists - O(n) instead of O(1), because of needing to move lines.

Additionally we have a space placeholder character for when the mouse moves to a new region, where there is no character from previous iterations.

## What was left out

For performance it would be possible to switch the buffers from arrays to linked lists.

Resizing would just need reparsing of the buffers and repositionning the cursor. But the rest of the implementation is expected to stay the same.

Inserting a line could be more efficient than inserting n times individual characters. This can be achieved by moving existing characters only once - to their final location.

Special characters (such as newline) were not addressed as it seemed as not the primary focus of the task. However, the implementation supports lines being below the designated width.

There should be much more test cases than there is currently, but this was more representative (instead of exaustive) - to show the main ideas. There are 24 tests.