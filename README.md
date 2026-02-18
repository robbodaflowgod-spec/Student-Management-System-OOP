# Student Management System (OOP)
**Course:** Object Oriented Software Design Methods  
**Assessment:** Project-Based CAT  

## 📌 Project Description
A Java-based application designed to manage student records. This project demonstrates the practical application of the four pillars of Object-Oriented Programming (OOP) to create modular, reusable, and maintainable software.

## 🚀 Features
* Create and store Student objects.
* Calculate academic grades based on marks.
* Display comprehensive student reports.

## 🏗️ OOP Concepts Demonstrated



1. **Abstraction**: Utilized an `abstract class Person` to define the foundational attributes (Name, ID) for any human entity in the system without allowing direct instantiation.
2. **Inheritance**: The `Student` class extends `Person`, inheriting core attributes while adding student-specific data like courses and marks.
3. **Encapsulation**: Student attributes (course, marks) are kept `private`. Access is controlled via public getter and setter methods to maintain data integrity.
4. **Polymorphism**: The `displayDetails()` method is defined in the base class and overridden in the `Student` class to provide a specialized implementation.

## 📊 Algorithmic Complexity
* **Time Complexity (Display):** $O(n)$ where $n$ is the number of students being iterated.
* **Space Complexity:** $O(n)$ for storing student objects in memory.

## 🛠️ How to Run
Ensure you have a JDK (like Red Hat OpenJDK) installed.
1. Compile: `javac Main.java`
2. Execute: `java Main`