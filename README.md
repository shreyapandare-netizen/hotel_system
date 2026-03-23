# Hotel Management System
Console-based Hotel Management System — Java 21 + MySQL (JDBC)

## Features
- View all rooms / available rooms
- Guest check-in with room assignment
- Guest check-out with automatic bill calculation
- View active and historical reservations
- Full data persistence via MySQL

## Prerequisites
- Java JDK 21+ → https://adoptium.net/
- MySQL Server 8.0+ → https://dev.mysql.com/downloads/mysql/
- MySQL Connector/J JAR → https://dev.mysql.com/downloads/connector/j/

## Step 1 — Database Setup
```bash
mysql -u root -p < sql/setup.sql
```
Or inside MySQL shell:
```sql
SOURCE /full/path/to/sql/setup.sql;
```

## Step 2 — Configure DB Credentials
Edit `src/DBConnection.java`:
```java
private static final String URL      = "jdbc:mysql://localhost:3306/hoteldb?useSSL=false&serverTimezone=UTC";
private static final String USER     = "root";           // your MySQL username
private static final String PASSWORD = "your_password";  // your MySQL password
```

## Step 3 — Compile
Place `mysql-connector-j-x.x.x.jar` in the project root, then:

**Windows:**
```bash
mkdir out
javac -cp ".;mysql-connector-j-x.x.x.jar" src/*.java -d out
```
**Linux/Mac:**
```bash
mkdir out
javac -cp ".:mysql-connector-j-x.x.x.jar" src/*.java -d out
```

## Step 4 — Run
**Windows:**
```bash
java -cp ".;mysql-connector-j-x.x.x.jar;out" HotelApp
```
**Linux/Mac:**
```bash
java -cp ".:mysql-connector-j-x.x.x.jar:out" HotelApp
```

## Database Schema
| Table          | Key Columns                                                              |
|----------------|--------------------------------------------------------------------------|
| `rooms`        | room_id, room_number, room_type, price_per_night, is_available           |
| `guests`       | guest_id, full_name, email, phone, id_proof                              |
| `reservations` | reservation_id, guest_id, room_id, check_in/out_date, total_amount, status |
