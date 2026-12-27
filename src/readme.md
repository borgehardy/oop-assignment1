# OOP Assignment 1: Course / University (Variant 7)

## Description
The program models a university that stores courses. A `Course` has a title,
a number of credits (1-10), a price (0 or more) and a flag showing whether
enrollment is open. The `University` keeps courses in an array and can add,
find and remove them, and calculate simple statistics.
Invalid values are rejected with `IllegalArgumentException`.

## Classes
- **Course**: one course; private fields, validation in setters, two constructors,
  `toString()`, a static ID generator, and behaviour methods
  (`applyDiscount`, `isFree`, `openEnrollment`, `closeEnrollment`).
- **University**: container with an array of courses; `add`, `findById`,
  `removeById`, `averagePrice`, `getOpenCourses`, `printAll`.
  It handles a full array (on add) and an empty one (on average and print).
- **Main**: demonstrates every method with labelled output, including one
  invalid value caught with `try/catch`.
- **CourseTest**: 9 checks (normal, boundary, invalid) printing PASS or FAIL.

## How to run
1. Open the project in IntelliJ IDEA (JDK 17 or newer).
2. Open `src/Main.java` and press the green run arrow next to `main`.
3. To run the tests, open `src/CourseTest.java` and press the run arrow next to `main`.

## AI usage
I used Claude (Anthropic) as a tutor: to understand the assignment, get hints on
the approach and typical mistakes, and review my code. I wrote the Java code
myself. The text of this README was drafted by Claude and checked by me.
I can send you link to chat if you ask
## Author
Omirzak Kuanyshbek, IT-2611, id: 260357, variant 7