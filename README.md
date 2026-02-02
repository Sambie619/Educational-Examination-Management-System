#  Academic Examination & Evaluation Management System

ExamFlow is a role-based web application designed to manage the complete academic examination lifecycle, including exam creation, student allocation, evaluation, scoring, and reporting.  
The system is built using Java web technologies with a strong focus on clean architecture, database-driven workflows, and real-world academic processes.

---

## 🚀 Features

### 👤 Role-Based Access
- **Admin** – Manage departments, courses, and batches
- **Academics** – Create exams, define passing criteria, allocate students, assign evaluators, and view reports
- **Trainer** – View assigned exams and enter student scores
- **HR** – View academic performance reports

---

### 📘 Exam Management
- Exam mode creation (Aptitude, Technical, Practical, etc.)
- Flexible passing criteria with multiple grading levels
- Exam creation linked to batches or combined batches
- Student allocation with eligibility control

---

### 🧑‍🎓 Student Management
- Add and manage students
- Support for combined batches
- Student experience management (optional, editable)

---

### 🧮 Evaluation & Scoring
- Trainer-based exam evaluation
- Automatic grading using rule-based passing criteria
- Secure score storage with comments

---

### 📊 Reports
- Exam-wise Result Report
- Batch-wise Performance Report
- Student-wise Progress Report
- Dynamic SQL-based reports using joins and filters

---

## 🛠️ Tech Stack

- **Backend:** Java, JSP, Servlets, JDBC  
- **Frontend:** HTML, CSS, JavaScript,Bootstrap  
- **Database:** MySQL  
- **Server:** Apache Tomcat  
- **Tools:** Eclipse IDE, MySQL Workbench  
- **Architecture:** MVC (Model–View–Controller)

---

## 🗂️ Project Structure

luminar_exam_management
│
├── src/main/java
│ └── com.luminar
│ ├── controller
│ ├── dao
│ ├── model
│ └── util
│
├── src/main/webapp
│ ├── admin
│ ├── academics
│ ├── trainer
│ ├── hr
│ ├── css
│ ├── js
│ ├── login.jsp
│ └── signup.jsp
│
├── WEB-INF
│ ├── lib
│ └── web.xml

---

## 🔐 Authentication & Security
- Session-based authentication
- Role-based authorization
- Restricted access to protected pages

---

## 📌 Key Highlights
- Real-world academic workflow design
- Rule-driven evaluation logic
- Support for combined batches
- Clean separation of roles and responsibilities
- SQL-optimized reporting

---

## 📄 How to Run
1. Import project into **Eclipse (Dynamic Web Project)**
2. Configure **Apache Tomcat**
3. Create database and tables using provided SQL scripts
4. Update DB credentials in `DBUtil.java`
5. Run on server and access via browser

---

## 📈 Future Enhancements
- PDF/Excel report export
- Pagination and search
- UI enhancement using Bootstrap
- Analytics dashboard

---

## 👨‍💻 Author
**Sabin Shah**  
Computer Science Graduate | Java Web Developer

---

