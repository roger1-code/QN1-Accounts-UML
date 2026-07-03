QN1-Accounts-UML

Project Description

This project is a Java program for a bank account module.
It is based on the UML class diagram given in Question One.

The program shows how to use:
- Interface
- Abstract class
- Inheritance
- Aggregation
- Deposit
- Withdrawal
- Interest
- Overdraft
- Customer total worth

Main Classes

- Statement: interface with generateStatement()
- Account: abstract parent class
- SavingsAccount: savings account with interest
- CurrentAccount: current account with overdraft
- Customer: stores customer details and account list
- Main: runs the sample program

How to Run

Open the project folder in Visual Studio Code.

Run this file:

src/Main.java

Or use the terminal:

javac src/*.java
java -cp src Main

Sample Output

Account: SAV001, Balance: 105000.0
Account: CUR001, Balance: -50000.0
Total worth: 55000.0

GitHub Repository

https://github.com/roger1-code/QN1-Accounts-UML
