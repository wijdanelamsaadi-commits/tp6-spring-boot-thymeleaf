# TP6 - Spring Boot and Thymeleaf

Simple school TP project using Spring Boot, Thymeleaf, Spring Data JPA, MySQL and H2.

## Features

- List students
- Add a student
- Edit a student
- Delete a student
- Validation on form fields
- H2 dev profile for quick testing
- MySQL profile for the real TP

## Structure

```text
src/main/java/com/example/tp6
  controller/StudentController.java
  entity/Student.java
  repository/StudentRepository.java
  service/StudentService.java
src/main/resources
  templates/students/list.html
  templates/students/form.html
  static/css/style.css
  application.properties
  application-dev.properties
  application-mysql.properties
sql/create_database.sql
```

## Run Tests

```powershell
.\mvnw.cmd clean test
```

## Run With H2 Dev Profile

```powershell
.\mvnw.cmd spring-boot:run -Dspring-boot.run.profiles=dev
```

Open:

```text
http://localhost:8080/students
```

Add student page:

```text
http://localhost:8080/students/new
```

## Run With MySQL

Create the database with `sql/create_database.sql`, then adjust credentials in:

```text
src/main/resources/application-mysql.properties
```

Run:

```powershell
.\mvnw.cmd spring-boot:run -Dspring-boot.run.profiles=mysql
```

## Eclipse

1. Open Eclipse.
2. Go to `File > Import > Existing Maven Projects`.
3. Select this project folder.
4. Wait for Maven dependencies to download.
5. Run `Tp6SpringBootThymeleafApplication` as a Spring Boot application.
6. Use the `dev` profile for quick testing if MySQL is not running.
