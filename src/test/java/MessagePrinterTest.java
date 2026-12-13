import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.lang.reflect.Method;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class MessagePrinterTest {
    private static Class<?> messagePrinterClass;

    @BeforeAll
    static void findMessagePrinterClass() {
        try {
            messagePrinterClass = Class.forName("MessagePrinter");
        } catch (ClassNotFoundException exception) {
            fail("Create MessagePrinter.java in Assignment_05 before running these tests.",
                    exception);
        }
    }

    @Test
    @DisplayName("all four print methods use the required type prefix")
    void printMethodsUseRequiredPrefixes() throws Exception {
        Object printer = messagePrinterClass.getConstructor().newInstance();
        Object value = new Object();
        String output = captureOutput(() -> {
            invoke(printer, "print", int.class, 7);
            invoke(printer, "print", double.class, 2.5);
            invoke(printer, "print", String.class, "hello");
            invoke(printer, "print", Object.class, value);
        });

        assertEquals("Got an Integer: 7" + System.lineSeparator()
                        + "Got a Double: 2.5" + System.lineSeparator()
                        + "Got a String: hello" + System.lineSeparator()
                        + "Got an Object: " + value
                        + System.lineSeparator(),
                output);
    }

    private static void invoke(
            Object target, String methodName, Class<?> parameterType, Object argument)
            throws Exception {
        Method method = messagePrinterClass.getMethod(methodName, parameterType);
        method.invoke(target, argument);
    }

    private static String captureOutput(ThrowingAction action) throws Exception {
        PrintStream originalOut = System.out;
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        try {
            System.setOut(new PrintStream(output));
            action.run();
        } finally {
            System.setOut(originalOut);
        }
        return output.toString();
    }

    @FunctionalInterface
    private interface ThrowingAction {
        void run() throws Exception;
    }
}
