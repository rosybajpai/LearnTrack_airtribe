# Design notes

LearnTrack is split into a few small layers so the console interaction, application rules, and in-memory storage have separate jobs.

## How a menu action moves through the app

`Main` reads the user's input and calls a service. The service applies the operation and asks a repository to save or find records. A repository owns its `ArrayList` and provides methods for accessing that data.

For example, adding a student follows this path:

1. The student menu reads first name, last name, email, and batch.
2. `StudentService` gets the next student ID from `IdGenerator`, creates a `Student`, and asks `StudentRepository` to save it.
3. The service returns the new student so the menu can show the generated ID.

## Entities and relationships

- `Person` holds the shared identity and contact fields. `Student` extends it with a batch and an active flag.
- `Course` holds its name, description, duration, and active flag.
- `Enrollment` links a student ID to a course ID and records a date and an `EnrollmentStatus`.
- `EnrollmentService` uses `StudentService` and `CourseService` to check that the referenced records exist before creating an enrollment.

`CourseStatus` represents the status requested by the menu. `CourseService` maps `ACTIVE` to `true` and `INACTIVE` to `false` on the course's active field. Enrollment states are represented by `EnrollmentStatus` values: `ACTIVE`, `COMPLETED`, and `CANCELLED`.

## Storage and IDs

The repositories keep records in `ArrayList` collections. The list returned by each `findAll` method is a copy of the repository's list, so callers cannot add or remove records in the repository by modifying that returned list. The objects inside it are still the same objects, which lets services update a student's or course's status.

`IdGenerator` uses a separate static counter for each entity type. IDs are unique within a running process, but the app has no file or database storage, so data and counters reset when it exits.

## Validation and errors

`InputValidator` centralizes conversion of text to integers. It trims surrounding whitespace and converts an invalid number into `InvalidInputException`. Services use `EntityNotFoundException` when a requested record is missing. The menus catch these exceptions and display their messages.

## Current scope

This is a console-based, in-memory learning project. It has no database, persistent file storage, login system, or graphical interface. The focus is on Java classes and objects, inheritance, enums, collections, service/repository separation, and basic exception handling.
