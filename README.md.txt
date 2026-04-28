# 📚 Library Management System

## 📌 Overview

The **Library Management System** is a console-based Java application developed using Object-Oriented Programming (OOP) principles.
It allows users to manage books and members, perform borrowing and returning operations, and search for books.

This project demonstrates core concepts like **classes, objects, encapsulation, and modular design**.

---

## 🎯 Features

* Add new books
* Register members
* Display all books
* Display available books
* Search books by keyword
* Borrow books
* Return books
* Menu-driven interface

---

## 🛠️ Technologies Used

* Java (JDK 21)
* IntelliJ IDEA
* ArrayList
* OOP concepts

---

## 📁 Project Structure

```id="lib001"
com.library
 ├── Book.java
 ├── Member.java
 ├── Library.java
 └── LibrarySystem.java
```

---

## ▶️ How to Run

1. Open project in IntelliJ IDEA
2. Configure JDK 21
3. Run:

```id="run001"
LibrarySystem.java
```

---

## 📊 Sample Output

```id="output001"
=== LIBRARY MANAGEMENT SYSTEM ===
1. Add New Book
2. Register Member
3. Display All Books
4. Display Available Books
5. Search Books
6. Borrow Book
7. Return Book
8. Exit
Enter choice: 1

=== ADD BOOK ===
ISBN: 20
Title: Fireblood
Author: GOT
Genre: Action , Medivial periods
✅ Book added!

=== LIBRARY MANAGEMENT SYSTEM ===
Enter choice: 2

=== REGISTER MEMBER ===
Member ID: 1
Name: akshay
Contact: 6513
✅ Member added!

=== LIBRARY MANAGEMENT SYSTEM ===
Enter choice: 3
ISBN: 20
Title: Fireblood
Author: GOT
Genre: Action , Medivial periods
Status: Available
----------------------------------------

=== LIBRARY MANAGEMENT SYSTEM ===
Enter choice: 4
ISBN: 20
Title: Fireblood
Author: GOT
Genre: Action , Medivial periods
Status: Available
----------------------------------------

=== LIBRARY MANAGEMENT SYSTEM ===
Enter choice: 5
Enter keyword: Fireblood
ISBN: 20
Title: Fireblood
Author: GOT
Genre: Action , Medivial periods
Status: Available
----------------------------------------

=== LIBRARY MANAGEMENT SYSTEM ===
Enter choice: 6
Member ID: 1
Book ISBN: 20
✅ Book borrowed!

=== LIBRARY MANAGEMENT SYSTEM ===
Enter choice: 4
No available books!

=== LIBRARY MANAGEMENT SYSTEM ===
Enter choice: 7
Member ID: 1
Book ISBN: 20
✅ Book returned!

=== LIBRARY MANAGEMENT SYSTEM ===
Enter choice: 4
ISBN: 20
Title: Fireblood
Author: GOT
Genre: Action , Medivial periods
Status: Available
----------------------------------------
```

---

## 🧠 Concepts Used

* Classes and Objects
* Encapsulation
* ArrayList
* Conditional statements (`if-else`)
* Loops (`for`, `while`)

---

## ⚠️ Limitations

* Data stored in memory only
* Console-based application
* No permanent storage

---


