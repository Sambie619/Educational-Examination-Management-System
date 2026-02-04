# 🎓 Academic Examination & Evaluation Management System

A full-stack, role-based web application for managing academic examinations, students, batches (including combined batches), evaluations, and performance reports.  
Built using **Java, JSP, Servlets, JDBC, MySQL**, and deployed on **Apache Tomcat**, following a clean **MVC architecture**.

---

## 🚀 Key Features

### 🔐 Authentication & Role-Based Access
- Secure login with session management
- Role isolation using Servlet Filters
- Supported roles:
  - **Admin**
  - **Academics**
  - **Trainer**
  - **HR**
- Direct URL access prevention

---

### 🏫 Admin Module
- Department Management (Add / Edit / Delete)
- Course Management
- Batch Management
- Supports **normal batches** and **combined batches**

---

### 🎓 Academics Module
- Create **combined batches** using batch mapping
- Student management (Add / Edit / Disable)
- Student experience management
- Exam mode configuration
- Passing criteria with **rule-driven grading**
- Exam creation and scheduling
- Allocate students to exams (supports combined batches)
- Assign trainers for evaluation
- Generate academic reports

---

### 🧑‍🏫 Trainer Module
- View only **assigned exams**
- Enter student scores and comments
- Automatic result/status assignment based on passing criteria
- Access performance reports

---

### 🧑‍💼 HR Module
- View academic performance reports
- Read-only access with strict role isolation

---

## 📊 Reports
- Exam-wise Result Report
- Batch-wise Performance Report
- Student-wise Progress Report  
(All generated dynamically using JDBC and SQL joins)

---

## 🛠 Tech Stack

- **Backend:** Java, JSP, Servlets, JDBC
- **Frontend:** HTML, CSS, Bootstrap
- **Database:** MySQL
- **Server:** Apache Tomcat 9
- **Architecture:** MVC (Model–View–Controller)

---

## 🔐 Security Highlights
- Servlet Filter–based authorization
- Session validation on all protected routes
- Automatic session invalidation on server restart
- Role-based URL access control

---

## 🗄 Database Highlights
- Normalized relational schema
- Foreign key constraints for integrity
- Batch mapping for combined batches
- Rule-based grading via passing criteria
- Complex SQL joins for reports

---

## ▶ How to Run the Project

1. Import the project into **Eclipse** as a *Dynamic Web Project*
2. Configure **MySQL** and update DB credentials in `DBUtil`
3. Deploy on **Apache Tomcat 9**
4. Access the application at:

