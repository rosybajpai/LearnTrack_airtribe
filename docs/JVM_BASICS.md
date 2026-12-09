# JVM basics

This note covers the Java runtime ideas used by LearnTrack.

## JDK, JVM, and running the program

The JDK is the development kit installed on the machine. It includes tools that compile Java source files and the runtime needed to run Java programs. The JVM (Java Virtual Machine) executes the compiled Java bytecode.

For LearnTrack, `Main.java` and the other `.java` files are source code. IntelliJ compiles them and starts the JVM when `Main.main` is run. The JVM begins at that `main` method and the program continues by calling the menu, service, and repository methods.

## Objects and types

Java has primitive types and reference types. LearnTrack uses primitive values such as `int` for IDs and course duration, and `boolean` for active status. These variables hold their values directly.

Types such as `String`, `LocalDate`, `Student`, `Course`, and `Enrollment` are reference types. A variable of one of these types refers to an object. For example, a repository's `ArrayList<Student>` holds references to Student objects. When a service changes a student's active field, it changes the same object held by the repository's list.

## Static fields

The ID counters in `IdGenerator` are `static`, so there is one student counter, one course counter, and one enrollment counter shared by the class during a run. Each call returns the current number and advances that counter. These counters are not stored between runs, so they start from their initial values when the program starts again.

## Exceptions

An exception interrupts the usual path through a method. `InputValidator` catches Java's `NumberFormatException` when text cannot be parsed as an integer and throws `InvalidInputException` with a clearer message. The menu catches that custom exception and prints the message so the user can try again.

Services throw `EntityNotFoundException` when an operation needs a student, course, or enrollment that is not in its repository. The menu catches it and reports the problem instead of letting the application terminate.
