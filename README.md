# Video Game Store Application

## Description
A video-game store e-commerce website with a REST API built with Java and Spring Boot, using MySQL database. 

Users can: 
- browse and search for games
- register and log-in
- add games to a cart
- update their profile
- check out

**Tools used:** Java, Spring Boot, Spring Data JPA, Spring Security with login tokens, MySQL, Maven, and Insomnia for API testing

## Screenshots

## Interesting code

## First-time setup (Windows Command Prompt)

**You'll need:** Git, JDK 17, and MySQL 8 running on port 3306, with `mysql` on your PATH.

1. Download the project:
   ```bat
   git clone https://github.com/Behlul10/capstone-3.git
   cd capstone-3
   ```
2. Create the database. Enter your MySQL password when asked. Running this again resets all the data.
   ```bat
   mysql -u root -p -e "source database/create_database_videogamestore.sql"
   ```

## Running the app

1. From the `capstone-3` folder, set your JDK 17 folder and MySQL password:
   ```bat
   set JAVA_HOME=C:\path\to\your\jdk-17
   set DB_PASSWORD=your_password
   ```
2. In the same window, start the API:
   ```bat
   .\mvnw.cmd spring-boot:run
   ```
3. Open http://localhost:8080/products to check that it works. Press `Ctrl + C` to stop it.

**Test login:** username `user`, password `password`