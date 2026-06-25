# BasicJdbcConnector

A lightweight, straightforward Java utility designed to demonstrate how to establish a connection to a **MySQL** database using **JDBC (Java Database Connectivity)**. This project covers the foundational steps of database operations, including driver registration, connection management, query execution, and resource cleanup.

## Features

* **MySQL Integration:** Pre-configured to work with MySQL databases using the modern `com.mysql.cj.jdbc.Driver`.
* **Prepared Statements:** Uses parameterized queries to ensure security against SQL injection attacks (if extending for dynamic queries).
* **Exception Handling:** Robust catch blocks to log and handle database connectivity errors gracefully.

---

## Prerequisites

Before running this project, ensure you have the following installed:

1. **Java Development Kit (JDK):** Version 8 or higher.
2. **MySQL Server:** Running locally or hosted remotely.
3. **MySQL Connector/J:** The JDBC driver library for MySQL.
   * If you are using **Maven**, add this dependency to your `pom.xml`:
     ```xml
     <dependency>
         <groupId>com.mysql</groupId>
         <artifactId>mysql-connector-j</artifactId>
         <version>8.0.33</version> </dependency>
     ```
   * If you are not using a build tool, download the `.jar` file and add it to your project's classpath.

---

## Setup & Configuration

1. **Clone the repository:**
   ```bash
   git clone [https://github.com/DarkLord13-cmyk/BasicJdbcConnector.git](https://github.com/DarkLord13-cmyk/BasicJdbcConnector.git)
   cd BasicJdbcConnector
