# 🏛️ Court Case Management System (JDBC)

## 📌 Project Overview

The Court Case Management System is a Java-based application developed using JDBC and MySQL. It helps manage court case records efficiently by performing CRUD operations (Create, Read, Update, Delete).

---

## 🚀 Features

* ➕ Add new case details
* 📄 View all cases
* 🔄 Update case status
* ❌ Delete case records
* 📋 Menu-driven console interface

---

## 🛠️ Technologies Used

* Java (Core Java)
* JDBC (Java Database Connectivity)
* MySQL Database
* Eclipse IDE

---

## 🗄️ Database Setup

### 1. Create Database

```sql
CREATE DATABASE court_db;
USE court_db;
```

### 2. Create Table

```sql
CREATE TABLE cases (
    case_id INT AUTO_INCREMENT PRIMARY KEY,
    case_title VARCHAR(100),
    case_type VARCHAR(50),
    filing_date DATE,
    status VARCHAR(50)
);
```

---

## ▶️ How to Run the Project

1. Clone the repository:

```bash
git clone https://github.com/kit2824bcs144-rohit/Java-Mini-Project.git
```

2. Open the project in Eclipse IDE

3. Add MySQL Connector/J (JDBC Driver)

4. Update database credentials in `DBConnection.java`:

```java
"root",
"your_password"
```

5. Run:

```bash
MainApp.java
```

---

## 🖥️ Sample Output

```
--- Court Case Management ---
1. Add Case
2. View Cases
3. Update Case
4. Delete Case
5. Exit
```

---

## 📂 Project Structure

```
CourtManagementSystem/
│
├── src/com/court/
│   ├── DBConnection.java
│   ├── AddCase.java
│   ├── ViewCases.java
│   ├── UpdateCase.java
│   ├── DeleteCase.java
│   └── MainApp.java
```

---

## 🧠 Key Concepts Used

* JDBC Connection
* PreparedStatement
* ResultSet
* CRUD Operations

---

## 👨‍💻 Author

**Rohith S**

---

## 📌 Conclusion

This project demonstrates how Java can be integrated with a database using JDBC to build a real-world application for managing court cases efficiently.
