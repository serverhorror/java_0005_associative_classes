# Assignment 05: Associative Classes

## Goal

* In Java 1, you made a class with fields, a constructor, getters, and setters.
* In Java 2, you used more than one constructor.
* In Java 3, you used setters in constructors.
* In Java 4, you made a class with rules and methods.

In this assignment, you will make two classes that work together. You will use
an object from one class inside the other class. You will also use method
overloading.

## Run the Tests

The project has tests for `MessageReader` and `MessagePrinter`.
Complete both classes before you run the tests.

On Windows, run:

```powershell
.\gradlew.bat test
```

On macOS or Linux, run:

```shell
./gradlew test
```

Gradle puts the test report in `build/reports/tests/test/index.html`.

---

## Part 1: Make the `MessagePrinter` Class

Create a class named `MessagePrinter` in the BlueJ project `Assignment_05`.

Add these four public methods:

| Method            | Output prefix     |
| :---------------- | :---------------- |
| `print(int v)`    | `Got an Integer:` |
| `print(double d)` | `Got a Double:`   |
| `print(String s)` | `Got a String:`   |
| `print(Object o)` | `Got an Object:`  |

Each method must print its prefix, one space, and the value. Print one message
on each line.

For example:

```text
Got an Integer: 7
Got a Double: 2.5
Got a String: hello
```

The methods have the same name. Their parameter types are different. Java uses
the parameter type to choose the method. This is method overloading.

For a simple tutorial with examples, read [Overloading Methods in the Java
Tutorial](https://download.oracle.com/javase/tutorial/java/javaOO/methods.html).

---

## Part 2: Make the `MessageReader` Class

Create a class named `MessageReader`. It must have a `MessagePrinter` field.
Use this object to print each value that you read.

Add a public method named `readMessages()`. In this method:

1. Make a `Scanner` that reads from `System.in`.
2. Use a `while` loop to read each input token.
3. Check for an `int` first. Then check for a `double`.
4. If the token is not a number, read it as a `String`.
5. Stop when the string is `EXIT`. Do not print `EXIT`.
6. Close the scanner when the loop ends.

Check for an `int` before you check for a `double`. A whole number can also be
read as a `double`.

Use `Scanner.hasNext()` in the loop. This lets the program stop when there is
no more input.

---

## Part 3: Run and Check Your Classes

Add a `main` method to `MessageReader`. Use it to start `readMessages()`.

Run the program. Enter these values, with a space between each value:

```text
7 2.5 hello EXIT 12
```

The program must print:

```text
Got an Integer: 7
Got a Double: 2.5
Got a String: hello
```

The program must not print `EXIT` or `12`.

---

## Part 4: Test Your Classes

1. Call each `MessagePrinter` method. Check the prefix and the value.
2. Enter an integer, a decimal number, and a word in `MessageReader`.
3. Enter `EXIT`. Check that the program stops.
4. Check that the scanner closes when the loop ends.
5. Try input that ends without `EXIT`. The loop must also stop at the end of
   the input.

---

## Part 5: Reference Solution

Try to make the classes first. Open the examples only when you need help.

<!-- markdownlint-disable MD033 -->
<details>
<summary>Show the complete MessagePrinter class</summary>

```java
public class MessagePrinter {
    public void print(int v) {
        System.out.println("Got an Integer: " + v);
    }

    public void print(double d) {
        System.out.println("Got a Double: " + d);
    }

    public void print(String s) {
        System.out.println("Got a String: " + s);
    }

    public void print(Object o) {
        System.out.println("Got an Object: " + o);
    }
}
```

</details>

<details>
<summary>Show the complete MessageReader class</summary>

```java
import java.util.Scanner;

public class MessageReader {
    private final MessagePrinter messagePrinter = new MessagePrinter();

    public void readMessages() {
        Scanner scanner = new Scanner(System.in);
        while (scanner.hasNext()) {
            if (scanner.hasNextInt()) {
                messagePrinter.print(scanner.nextInt());
            } else if (scanner.hasNextDouble()) {
                messagePrinter.print(scanner.nextDouble());
            } else {
                String message = scanner.next();
                if (message.equals("EXIT")) {
                    break;
                }
                messagePrinter.print(message);
            }
        }
        scanner.close();
    }

    public static void main(String[] args) {
        new MessageReader().readMessages();
    }
}
```

</details>
<!-- markdownlint-enable MD033 -->
