# Java Helpdesk Management System

A desktop helpdesk ticket application built with Java Swing and MySQL.

## Features
- Create support tickets with requester, category, priority and description
- View all tickets in a table
- Update ticket status
- Search tickets by requester or subject

## Requirements
- JDK 17+
- MySQL 8+
- MySQL Connector/J (JAR)

## Setup
1. Run `database/helpdesk.sql` in MySQL Workbench.
2. Open `src/main/java/com/example/helpdesk/DB.java` and update the database username/password.
3. Add MySQL Connector/J to the project classpath.
4. Compile and run `Main.java`.

Example command (replace the connector path):
```bash
javac -cp ".;mysql-connector-j-8.x.x.jar" -d out src/main/java/com/example/helpdesk/*.java
java -cp "out;mysql-connector-j-8.x.x.jar" com.example.helpdesk.Main
```
On macOS/Linux, replace `;` with `:`.

This is an academic starter implementation. Change the credentials before use.
