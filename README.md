# OOP in Java - Class Practice

This repository contains Java exercises we practiced in class while studying **Object-Oriented Programming (OOP)**.

## What we practiced

- Classes and objects
- Fields and constructors (default and parameterized)
- Methods and method calls
- `this` keyword usage
- Object interaction (passing objects as parameters)
- Basic business logic in class methods
- Arrays of objects

## Project structure

- `src/Main.java` - starter entry point
- `src/Animal.java` - object creation and field access
- `src/BankAccount.java` - deposit/withdraw/balance behavior
- `src/Book.java` - array of `Book` objects and display
- `src/Car.java` - default and parameterized constructors
- `src/Circle.java` - area calculation using a method
- `src/Employee.java` - salary update by percentage
- `src/Laptop.java` - object comparison via method parameter
- `src/Person.java` - greeting between two objects
- `src/Rectangle.java` - area calculation from dimensions
- `src/Student.java` - constructor overloading and display

## How we ran this in class

From the project root:

```powershell
javac src\*.java
java -cp src Main
```

To run each exercise class individually:

```powershell
java -cp src Animal
java -cp src BankAccount
java -cp src Book
java -cp src Car
java -cp src Circle
java -cp src Employee
java -cp src Laptop
java -cp src Person
java -cp src Rectangle
java -cp src Student
```

## Verification

All classes above were compiled and executed successfully in PowerShell on **2025-12-04**.
