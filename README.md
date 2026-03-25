# File Handling in Java - Simple Demo

## Overview
This project demonstrates File Handling in Java using simple and beginner-friendly examples.

File handling allows a program to create, read, write, and update files, helping store data permanently instead of keeping it only in memory.

---

## Features
- Create a file
- Write data into a file
- Read data from a file
- Append data to an existing file
- Exception handling using try-catch

---

## What is File Handling?

File handling is used to perform operations on files such as reading, writing, and storing data permanently.

Example:
```java
FileWriter writer = new FileWriter("test.txt");
writer.write("Hello World");
