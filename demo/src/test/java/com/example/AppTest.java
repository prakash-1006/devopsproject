package com.example;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;


public class AppTest {

    @Test
    public void testGreetingSingleStudent() {
        String input = "1\nJohn Doe\n";
        ByteArrayInputStream in = new ByteArrayInputStream(input.getBytes());
        System.setIn(in);
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));

        App.main(new String[0]);

        String output = out.toString();
        assertTrue(output.contains("Enter the number of students"));
        assertTrue(output.contains("Hello John Doe, welcome to the class!"));
        assertTrue(output.contains("Greeting session complete."));
    }

    @Test
    public void testInvalidNumber() {
        String input = "abc\n";
        ByteArrayInputStream in = new ByteArrayInputStream(input.getBytes());
        System.setIn(in);
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));

        App.main(new String[0]);

        String output = out.toString();
        assertTrue(output.contains("Invalid number. Exiting."));
    }

    @Test
    public void testEmptyNameSkipped() {
        String input = "1\n\n";
        ByteArrayInputStream in = new ByteArrayInputStream(input.getBytes());
        System.setIn(in);
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));

        App.main(new String[0]);

        String output = out.toString();
        assertTrue(output.contains("Empty name skipped."));
    }
}
