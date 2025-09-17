# 🍽️ Restaurant System (Java OOP Exercise)

This project is a simple **console-based restaurant system** written in Java.  
It is designed as an **object-oriented programming (OOP) exercise** using composition.

---

## ✨ Features
- Open and close the restaurant
- Show menu and order food
- Add dishes to menu
- Add staff members
- Show all staff
- Manage tables:
    - Show all tables (free or booked)
    - Book a table
    - Free a table

---

## Classes Overview

### `Restaurant`
- Holds a `Menu`, a `Kitchen`, a list of `Staff`, and a list of `Table`s
- Handles opening/closing and taking orders

### `Menu`
- Stores a list of dishes and their prices
- Can display the menu and add new dishes

### `Kitchen`
- Responsible for "cooking" dishes (simulated with printouts)

### `Staff`
- Represents a staff member with a name and role

### `Table`
- Represents a table in the restaurant
- Can be **booked** or **unbooked** by guests

### `Main`
- Console interface
- Handles user input with a simple text menu
- Calls methods from `Restaurant` and related classes

---

## ▶️ How to Run
1. Open the project in **IntelliJ IDEA** (or any Java IDE).
2. Run the `Main.java` file.
3. Use the console menu to interact with the system

---

## 📚 Learning Goals
- Practice **object-oriented design** with multiple classes
- Use **composition** (Restaurant "has a" Menu, Kitchen, Staff, Tables)
