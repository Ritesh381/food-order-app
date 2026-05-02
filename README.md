# Food Order System (Spring Boot MVC)

A Spring Boot MVC web application for managing restaurants and their menu items. The app uses JSP + JSTL for the UI, Spring Data JPA (Hibernate) for persistence, and MySQL as the database.

## Features
- Create, list, and update restaurants
- Create and list menu items linked to restaurants
- Inner join view of restaurant + menu item details
- Basic validation and error handling
- Seed data via `data.sql`

## Tech Stack
- Spring Boot 4.x
- Spring MVC
- Spring Data JPA (Hibernate)
- MySQL
- JSP + JSTL
- Maven
- JUnit + Mockito

## Project Structure
```
src/main/java/com/example/foodorder/
  controller/
  service/
  repository/
  entity/
  exception/
  FoodOrderApplication.java

src/main/webapp/WEB-INF/views/
  restaurant-form.jsp
  menu-form.jsp
  restaurant-list.jsp
  menu-list.jsp
  restaurant-edit.jsp
  restaurant-menu.jsp

src/main/resources/
  application.properties
  data.sql
  static/css/style.css
```

## Prerequisites
- Java 17+
- Maven 3.9+
- MySQL 8+

## Database Setup
Create the database and user (adjust username/password if needed):

```sql
CREATE DATABASE IF NOT EXISTS food_order_db
  DEFAULT CHARACTER SET utf8mb4
  DEFAULT COLLATE utf8mb4_0900_ai_ci;

CREATE USER IF NOT EXISTS 'foodapp'@'localhost' IDENTIFIED BY 'foodapp_pass';
GRANT ALL PRIVILEGES ON food_order_db.* TO 'foodapp'@'localhost';
FLUSH PRIVILEGES;
```

## Configure Application
Update MySQL credentials in:
- `src/main/resources/application.properties`

```
spring.datasource.url=jdbc:mysql://localhost:3306/food_order_db
spring.datasource.username=foodapp
spring.datasource.password=foodapp_pass
```

## Run the App
From the project root:

```
./mvnw spring-boot:run
```

App runs at `http://localhost:8080`.

## Pages / Routes
- `/restaurants` - list restaurants
- `/restaurants/new` - add restaurant
- `/restaurants/edit/{id}` - edit restaurant
- `/menu-items` - list menu items
- `/menu-items/new` - add menu item
- `/restaurants/menu` - join view

## Seed Data
Sample data is loaded from:
- `src/main/resources/data.sql`

If you restart and see duplicate key errors, either clear the tables or delete rows, or remove `data.sql` after the initial load.

## Run Tests
```
./mvnw test
```

## Notes
- JSP views are located under `src/main/webapp/WEB-INF/views` and are not directly accessible by URL.
- If you add new JSPs, ensure they use the JSTL taglib URI `jakarta.tags.core`.
