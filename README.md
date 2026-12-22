
# Shape Library as a Package

## Problem Number: 49

## Project Description
This project demonstrates the creation and usage of a user-defined Java package named `shapes`.

The package contains classes for different geometric shapes. A separate package named `app` imports these classes and uses their methods to calculate area, circumference, and perimeter.

## Objectives
- Create a user-defined Java package.
- Implement classes for different geometric shapes.
- Demonstrate package importing and usage.
- Understand access modifiers in Java.
- Perform calculations using classes and objects.

## Shapes Implemented
1. Circle
   - Area
   - Circumference
2. Rectangle
   - Area
   - Perimeter
3. Triangle
   - Area

## Technologies Used
- Java
- VS Code
- Git
- GitHub

## Project Structure
```text
ShapeLibrary/
├── src/
│   ├── shapes/
│   │   ├── Circle.java
│   │   ├── Rectangle.java
│   │   └── Triangle.java
│   └── app/
│       └── Main.java
├── output/
├── report/
├── README.md
└── .gitignore
```

## Compilation and Execution

Compile the program:

```bash
javac -d output src/shapes/*.java src/app/Main.java
```

Run the program:

```bash
java -cp output app.Main
```

## Sample Output

```text
SHAPE LIBRARY
--------------------
Circle Area: 78.53981633974483
Circle Circumference: 31.41592653589793
Rectangle Area: 50.0
Rectangle Perimeter: 30.0
Triangle Area: 24.0
```

## Concepts Used
- Packages and imports
- Classes and objects
- Constructors
- Encapsulation
- Access modifiers
- Methods

## Conclusion
The project demonstrates how to create and use user-defined packages in Java. It also shows how classes can be organized into separate packages and accessed using import statements.

## Author
Student Project – Problem Number 49
