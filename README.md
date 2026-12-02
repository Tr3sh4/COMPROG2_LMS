# 💰 LearnLend – Loan Management System

**LearnLend** is a desktop loan management system for **students who need financial support for their academic needs**. Students can register, apply for a loan, and pay it monthly, while admins review applications, approve or reject loans, and generate reports.

This project was made at the **Technological Institute of the Philippines – Quezon City**, S.Y. 2023–2024.

---

## ✨ Features

### 👩‍🎓 For Clients (Students)
- **Register and Login** with a unique account number
- **Apply for a loan** with personal, contact, bank, and address details
- **Requirements checklist:** Valid ID, Valid ID of Guardian, and Proof of Enrollment
- **View application status** (Pending, Approved, or Denied)
- **Pay loan** in monthly installments
- **View loan schedule** with installment, payment, balance, and status (Paid, Pending, Overdue)

### 🛠️ For Admins
- **Search applications** by Application ID
- **Approve or reject** loan applications
- **Search loans** by Loan ID
- **Generate reports** of loans and payments

### 📊 Loan Rules
| Rule | Value |
|---|---|
| Payment term | 12 monthly payments |
| Interest rate | 5% |
| Late penalty | 2% per overdue month |

---

## 🛠️ Tech Stack

| Category | Technology |
|---|---|
| Language | Java 21 |
| GUI | Java Swing |
| Build Tool | Maven |
| IDE | Apache NetBeans |
| Data Storage | Text files (File I/O) |

---

## 📂 Project Structure

```
COMPROG2_LMS/
├── src/main/java/group4/loanmanagementsystem/
│   ├── Main.java            # Program logic and start point
│   ├── Window.java          # Swing screens and layout
│   ├── User.java            # Base class for Admin and Client
│   ├── Admin.java
│   ├── Client.java
│   ├── Application.java     # Loan application
│   ├── Loan.java            # Loan details and schedule
│   ├── PaymentPeriod.java   # Monthly payment
│   ├── Transaction.java     # Payment records
│   └── Helpers.java         # Shared functions
├── src/main/images/         # Background image
├── src/main/user_data/      # Saved admin and client accounts (.txt)
└── pom.xml
```

---

## 🚀 How to Run

1. Install **Java 21 (JDK)** and **Apache NetBeans**.
2. Click the green **Code** button on this page, then **Download ZIP**, and unzip it.
3. In NetBeans, click **File → Open Project** and select the project folder.
4. Click **Run** (▶).

### Sample Accounts
| Role | Username | Password |
|---|---|---|
| Admin | `admin1` | `pass` |
| Client | `client1` | `pass` |
