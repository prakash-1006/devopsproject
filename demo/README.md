# Student Greeting System

Maven-based Java console application to greet multiple students by name.

## Features
- Interactive input for number of students.
- Personalized greetings.
- Handles invalid input and empty names.
- Full unit tests.

## Build and Run
From `demo/` directory:

```bash
mvn clean compile
mvn test  # Run tests
mvn exec:java -Dexec.mainClass=com.example.App  # Run app
```

Or in IDE: Run `com.example.App#main`.

## Demo
```
Enter the number of students: 2
Enter name of student 1: Alice
Hello Alice, welcome to the class!
Enter name of student 2: Bob
Hello Bob, welcome to the class!
Greeting session complete.
```

## Structure
- `pom.xml`: Maven config (Java 17).
- `src/main/java/com/example/App.java`: Main logic.
- `src/test/java/com/example/AppTest.java`: JUnit 5 tests.


