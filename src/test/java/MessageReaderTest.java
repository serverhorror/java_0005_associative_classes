import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class MessageReaderTest {
    private static Class<?> messageReaderClass;

    @BeforeAll
    static void findMessageReaderClass() {
        try {
            messageReaderClass = Class.forName("MessageReader");
        } catch (ClassNotFoundException exception) {
            fail("Create MessageReader.java in Assignment_05 before running these tests.",
                    exception);
        }
    }

    @Test
    @DisplayName("reader prints each input type, stops at EXIT, and closes its scanner")
    void readsAndPrintsValuesUntilExit() throws Exception {
        TrackingInputStream input = new TrackingInputStream(
                "7 2.5 hello EXIT 12".getBytes(StandardCharsets.UTF_8));
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        java.io.InputStream originalIn = System.in;

        try {
            System.setIn(input);
            System.setOut(new PrintStream(output));
            Object reader = messageReaderClass.getConstructor().newInstance();
            Method readMessages = messageReaderClass.getMethod("readMessages");
            readMessages.invoke(reader);
        } finally {
            System.setIn(originalIn);
            System.setOut(originalOut);
        }

        String printed = output.toString();
        assertTrue(printed.contains("Got an Integer: 7"));
        assertTrue(printed.contains("Got a Double: 2.5"));
        assertTrue(printed.contains("Got a String: hello"));
        assertFalse(printed.contains("EXIT"));
        assertFalse(printed.contains("12"));
        assertTrue(input.isClosed());
    }

    private static final class TrackingInputStream extends ByteArrayInputStream {
        private boolean closed;

        private TrackingInputStream(byte[] input) {
            super(input);
        }

        @Override
        public void close() {
            closed = true;
        }

        private boolean isClosed() {
            return closed;
        }
    }
}
