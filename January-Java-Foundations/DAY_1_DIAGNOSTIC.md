# Day 01 — Java Diagnostic Assessment

**Date:** January 1, 2027  
**Program:** Backend Engineering 2027  
**Focus:** Java Foundations

##  Objective

Evaluate existing Java knowledge, identify strengths and weaknesses, and establish a foundation for the 2027 Backend Engineering learning journey.

## Topics Assessed

- Java operators and expressions
- Methods, parameters, and return values
- Classes and objects
- Arrays and ArrayList
- Exception handling
- Inheritance and polymorphism
- Interfaces and abstraction
- Practical problem-solving
- Defensive programming

##  Assessment Results

|Topic |                                       Assessment |
| Operators and expressions                      | Strong |
| Methods and return values                       | Good |
| OOP and objects                                 | Strong |
| Arrays and collections                          | Good |
| Inheritance and polymorphism                    | Strong |
| Interfaces and abstraction                      | Developing |
| Exception handling                               | Good |
| Defensive programming                             | Developing |
| Practical problem-solving                          | Good |

*These are provisional assessments based on today's diagnostic exercises.*

##  Practical Exercise — Calculate Average

### Problem

Implement a Java method that accepts an integer array, calculates its average, and returns the result as a double.

### Implementation

```java
public static double calculateAverage(int[] arr) {

    if (arr == null || arr.length == 0) {
        throw new IllegalArgumentException(
            "Array cannot be empty or null"
        );
    }

    int sum = 0;

    for (int i = 0; i < arr.length; i++) {
        sum += arr[i];
    }

    double average = (double) sum / arr.length;

    return average;
}
```

### Test Data

```java
int[] numbers = {80, 70, 90, 60};
```

**Expected output:**

```text
The average is: 75.0
```

### Invalid Input Test

An empty array was supplied to verify input validation.

The method correctly threw an `IllegalArgumentException`.

The exception was handled in the calling method using `try-catch`.

##  Key Concepts Learned

1. Integer division and floating-point division behave differently.
2. Array and ArrayList have different sizing characteristics.
3. Java generics require reference types, which is why wrapper classes such as Integer are used.
4. A subclass object can be referenced through its superclass.
5. Method overriding enables runtime polymorphism.
6. Interfaces define contracts that implementing classes must follow.
7. `throw` explicitly throws an exception.
8. `throws` declares exceptions that a method may pass to its caller.
9. `try-catch` allows controlled exception handling.
10. Null checks should precede operations that access an object's members.
11. Separating business logic from program execution improves code organization.

##  Areas Requiring Further Development

- Deeper understanding of interfaces and abstraction.
- Method return types and method design.
- Defensive programming and input validation.
- More independent Java problem-solving.
- Practical application of exception handling.

##  Day 1 Reflection

Today's diagnostic confirmed that I already have a foundation in Java and object-oriented programming.

It also exposed areas that require deeper understanding, particularly interface design, defensive programming, and method implementation.

My priority is not merely to write code that works, but to understand why it works, handle invalid situations properly, and develop the discipline required for professional backend engineering.

**Commitment:** Learn deeply. Build seriously. Earn intelligently.