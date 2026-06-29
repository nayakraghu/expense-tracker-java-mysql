CREATE DATABASE IF NOT EXISTS expense_db; USE expense_db;
CREATE TABLE IF NOT EXISTS users(id INT AUTO_INCREMENT PRIMARY KEY,username VARCHAR(50),password VARCHAR(50));
INSERT INTO users(username,password) VALUES('admin','admin123');
CREATE TABLE IF NOT EXISTS expenses(id INT AUTO_INCREMENT PRIMARY KEY,title VARCHAR(100),category VARCHAR(100),type VARCHAR(20),amount DOUBLE,expense_date DATE);
INSERT INTO expenses(title,category,type,amount,expense_date) VALUES('Salary','Job','Income',50000,'2024-01-01'),('Rent','Housing','Expense',12000,'2024-01-05'),('Freelance','Job','Income',15000,'2024-01-15'),('Groceries','Food','Expense',3000,'2024-01-20'),('EMI','Loan','Expense',8000,'2024-02-01');
