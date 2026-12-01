# MFEO Cafe & Restaurant — Full Stack Food Ordering Website

A complete, responsive, pure-vegetarian food ordering web application built for **MFEO Cafe & Restaurant** using **Java 21**, **Spring Boot 3**, **Spring MVC**, **Spring Data JPA**, **Spring Security**, **Thymeleaf**, **Bootstrap 5**, and **MySQL 8**.

---

## Restaurant Information

- **Name:** MFEO Cafe & Restaurant (100% Pure Vegetarian)
- **WhatsApp Ordering Number:** `+91 7869547106` (`https://wa.me/917869547106`)
- **Printed Menu Contact:** `889949293` *(marked as unverified/incomplete — calling disabled until confirmed)*
- **Address:** MFEO Cafe & Restaurant, Indore - Ujjain Road, Opposite to SVVV, Near Escape Cafe, Baroli, Indore, Madhya Pradesh - 453111, India.
- **Google Maps:** [Open Location](https://maps.app.goo.gl/ATjTdMhnTJV5g9yq7)

---

## Key Features

- **Complete Menu (15 Categories, 111 Pure-Veg Items):**
  Salad, Papad, Raita, Rice, Bread & Paratha, Main Course, Dal, Combo & Thali, Breakfast, Maggi, Juice & Shake, Burger, Snacks, Pizza, and Sandwich — loaded dynamically from MySQL with individual pure-vegetarian food images (`loading="lazy"` + fallback `/images/food/veg-fallback.svg`).
- **Authentication & Security:**
  - Registration with Full Name, 10-digit Mobile Number, Email, Password & Confirm Password.
  - Login with **Email or Mobile Number**, **BCrypt** password hashing, and **Remember Me** (30-day token).
  - Duplicate email & duplicate mobile number prevention.
  - Pending cart preservation: clicking **Add to Cart** while logged out redirects to Login/Register and automatically adds the item and returns to the menu right after authentication.
- **Shopping Cart & Order Review:**
  - Add, remove, increase/decrease quantity, item-wise subtotals, total item count, and grand total calculated server-side from database prices.
  - Full **Order Review** summary page displaying customer name, mobile number, item breakdown, grand total, message preview, **Continue Shopping**, and **Place Order on WhatsApp**.
- **WhatsApp Ordering Redirection:**
  - Generates a formatted, URL-encoded order message and opens `https://wa.me/917869547106?text=...` in a new tab. The customer presses **Send** in WhatsApp manually, and the restaurant confirms preparation directly.

---

## Project Structure

```text
MfeoCafeRestaurant/
├── pom.xml
├── mvnw / mvnw.cmd
├── .gitignore
├── src/main/java/com/mfeo/cafe/
│   ├── NifoCafeApplication.java
│   ├── config/
│   ├── controller/
│   ├── dto/
│   ├── entity/
│   ├── exception/
│   ├── repository/
│   ├── service/
│   │   └── impl/
│   └── util/
└── src/main/resources/
    ├── application.properties
    ├── application-local.properties.example
    ├── data.sql
    ├── static/
    │   ├── css/style.css
    │   ├── js/app.js
    │   └── images/food/veg-fallback.svg
    └── templates/
        ├── fragments/
        ├── index.html
        ├── menu.html
        ├── login.html
        ├── register.html
        ├── cart.html
        ├── order-review.html
        ├── contact.html
        └── error.html
```

---

## Setup & IntelliJ IDEA Guide

### 1. Install and Configure JDK 21
1. Install **JDK 21** (or JDK 21+ with Java 21 bytecode target configured in `pom.xml`).
2. Verify installation in terminal:
   ```powershell
   java -version
   ```
3. In IntelliJ IDEA, go to **File → Project Structure → Project**, select **SDK 21** (or newer JDK with Language Level `21`), and click **OK**.

### 2. Open the Project in IntelliJ IDEA
1. Open IntelliJ IDEA and choose **Open**.
2. Select the `MfeoCafeRestaurant` folder (`D:\AntiGravity\MfeoCafeRestaurant`).
3. Trust the project when prompted.

### 3. Import Maven Dependencies
1. IntelliJ automatically detects `pom.xml`.
2. If dependencies do not download automatically, open the **Maven** tool window on the right and click **Reload All Maven Projects**.

### 4. Create the MySQL 8 Database
1. Start your local **MySQL 8** server (default port `3306`).
2. Create the database (or let Hibernate auto-create it via `createDatabaseIfNotExist=true`):
   ```sql
   CREATE DATABASE IF NOT EXISTS mfeo_cafe_db
     CHARACTER SET utf8mb4
     COLLATE utf8mb4_unicode_ci;
   ```
3. Tables (`users`, `categories`, `foods`) and all 15 categories / 111 menu items are created and seeded automatically on first startup by `MenuDataInitializer`. A reference SQL seed script is also provided at `src/main/resources/data.sql`.

### 5. Configure Database Credentials (Never Commit Real Passwords)
Choose **either** option:

- **Option A — Gitignored Local File (Recommended for Local IntelliJ Runs):**
  1. Copy `src/main/resources/application-local.properties.example` to `application-local.properties` in the project root (or inside `src/main/resources/application-local.properties`).
  2. Update `spring.datasource.password` with your local MySQL password (example placeholder: `NifoLocal@2026`).
  3. Both `application-local.properties` paths are listed in `.gitignore`.

- **Option B — Environment Variables (Recommended for Production / CI):**
  ```powershell
  $env:DB_URL="jdbc:mysql://localhost:3306/mfeo_cafe_db?createDatabaseIfNotExist=true&useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=Asia/Kolkata"
  $env:DB_USERNAME="root"
  $env:DB_PASSWORD="your-local-or-prod-password"
  $env:REMEMBER_ME_KEY="change-this-random-secret-in-production"
  ```

### 6. Run the Spring Boot Application
- In IntelliJ IDEA: open `src/main/java/com/mfeo/cafe/NifoCafeApplication.java` and click **Run 'NifoCafeApplication'**.
- Or run with the Maven Wrapper from terminal:
  ```powershell
  .\mvnw.cmd spring-boot:run
  ```
- Open your browser at: **http://localhost:8080**

### 7. Test the Website & Run Automated Tests
Run the full JUnit + Spring Boot test suite:
```powershell
.\mvnw.cmd test
```
Verify manually in the browser:
1. Visit `http://localhost:8080` and scroll through all 15 categories and food items.
2. Click **Add to Cart** while signed out — verify redirect to `/login`, register or sign in, and confirm the selected item is automatically added and you return to the menu.
3. Visit `/cart` to adjust quantities and totals.
4. Click **Review Order Summary** (`/order-review`), inspect prices and customer info, then click **Place Order on WhatsApp** to verify the formatted message redirects to `https://wa.me/917869547106?text=...`.
5. Visit `/contact` to check the address, unverified printed contact notice (`889949293`), WhatsApp contact button, and Google Maps links.

### 8. Build the Executable JAR File
```powershell
.\mvnw.cmd clean package
```
Run the packaged JAR:
```powershell
java -jar target/mfeo-cafe-restaurant-1.0.0.jar
```
