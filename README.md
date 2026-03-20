# CompanyWebsite – Spring Boot Full-Stack Application

## 📋 Overview
A complete company website with public storefront and secure admin panel, built with:
- **Backend**: Spring Boot 3.2, Spring MVC, Spring Data JPA, Spring Security
- **Frontend**: Thymeleaf, Bootstrap 5, Font Awesome
- **Database**: MySQL 8
- **Build Tool**: Maven

---

## 🏗️ Project Structure

```
CompanyWebsite/
├── pom.xml
├── schema.sql                          ← SQL schema + seed data
├── src/main/
│   ├── java/in/sp/main/
│   │   ├── CompanyWebsiteApplication.java
│   │   ├── config/
│   │   │   ├── SecurityConfig.java
│   │   │   ├── MvcConfig.java
│   │   │   └── DataInitializer.java
│   │   ├── controller/
│   │   │   ├── publicsite/
│   │   │   │   ├── HomeController.java
│   │   │   │   ├── ProductPublicController.java
│   │   │   │   ├── OffersPublicController.java
│   │   │   │   ├── GalleryPublicController.java
│   │   │   │   └── DeliveryController.java
│   │   │   └── admin/
│   │   │       ├── AdminDashboardController.java
│   │   │       ├── AdminProductController.java
│   │   │       ├── AdminOfferController.java
│   │   │       ├── AdminGalleryController.java
│   │   │       ├── AdminOrderController.java
│   │   │       └── AdminCategoryController.java
│   │   ├── service/
│   │   │   ├── ProductService.java
│   │   │   ├── CategoryService.java
│   │   │   ├── OfferService.java
│   │   │   ├── OrderService.java
│   │   │   ├── GalleryService.java
│   │   │   ├── FileUploadService.java
│   │   │   └── impl/
│   │   │       ├── ProductServiceImpl.java
│   │   │       ├── CategoryServiceImpl.java
│   │   │       ├── OfferServiceImpl.java
│   │   │       ├── OrderServiceImpl.java
│   │   │       ├── GalleryServiceImpl.java
│   │   │       ├── FileUploadServiceImpl.java
│   │   │       └── CustomUserDetailsService.java
│   │   ├── repository/
│   │   │   ├── ProductRepository.java
│   │   │   ├── CategoryRepository.java
│   │   │   ├── OfferRepository.java
│   │   │   ├── OrderRepository.java
│   │   │   ├── GalleryRepository.java
│   │   │   └── AdminUserRepository.java
│   │   ├── entity/
│   │   │   ├── Product.java
│   │   │   ├── Category.java
│   │   │   ├── Offer.java
│   │   │   ├── Order.java
│   │   │   ├── Gallery.java
│   │   │   └── AdminUser.java
│   │   └── dto/
│   │       ├── ProductDTO.java
│   │       ├── OfferDTO.java
│   │       └── OrderDTO.java
│   └── resources/
│       ├── application.properties
│       ├── templates/
│       │   ├── public/
│       │   │   ├── home.html
│       │   │   ├── products.html
│       │   │   ├── product-detail.html
│       │   │   ├── offers.html
│       │   │   ├── gallery.html
│       │   │   ├── delivery.html
│       │   │   ├── delivery-confirmation.html
│       │   │   ├── about.html
│       │   │   └── 403.html
│       │   └── admin/
│       │       ├── login.html
│       │       ├── dashboard.html
│       │       ├── products/list.html, form.html
│       │       ├── offers/list.html, form.html
│       │       ├── orders/list.html, view.html
│       │       ├── gallery/list.html
│       │       └── categories/list.html
│       └── static/
│           ├── css/style.css, admin.css
│           └── js/main.js, admin.js
```

---

## 🚀 Step-by-Step Setup Guide

### Prerequisites
| Tool | Version |
|------|---------|
| Java JDK | 17 or higher |
| Apache Maven | 3.8+ |
| MySQL Server | 8.0+ |
| IDE | IntelliJ IDEA / Eclipse / VS Code |

---

### Step 1: Set Up MySQL Database

Open MySQL Workbench or terminal and run:

```sql
CREATE DATABASE company_website
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;
```

Or run the full `schema.sql` file:
```bash
mysql -u root -p < schema.sql
```

---

### Step 2: Configure Database Credentials

Open `src/main/resources/application.properties` and update:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/company_website?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true
spring.datasource.username=root          # ← your MySQL username
spring.datasource.password=root          # ← your MySQL password
```

---

### Step 3: Create Upload Directory

The app saves uploaded images to a local `uploads/` folder in the project root.
Spring Boot creates it automatically, but you can also create it manually:

```bash
mkdir -p uploads/products uploads/gallery uploads/orders
```

On first run, the `DataInitializer` bean will:
- Create a default **admin user** (username: `admin`, password: `admin123`)
- Seed **5 default categories**

---

### Step 4: Build the Project

```bash
# From project root (where pom.xml is)
mvn clean install -DskipTests
```

---

### Step 5: Run the Application

```bash
mvn spring-boot:run
```

Or run the JAR directly:
```bash
java -jar target/CompanyWebsite-1.0.0.jar
```

---

### Step 6: Access the Application

| URL | Description |
|-----|-------------|
| http://localhost:8080 | Public Home Page |
| http://localhost:8080/products | Products Page |
| http://localhost:8080/offers | Offers Page |
| http://localhost:8080/gallery | Gallery Page |
| http://localhost:8080/delivery | Home Delivery Form |
| http://localhost:8080/about | About Page |
| http://localhost:8080/admin/login | **Admin Login** |
| http://localhost:8080/admin/dashboard | Admin Dashboard (after login) |

---

## 🔐 Default Admin Credentials

```
Username: admin
Password: admin123
```

> ⚠️ **Change these immediately in production!**
> Go to Admin → (update via DB or add a change-password feature)

---

## 📦 Admin Panel Features

| Module | Features |
|--------|----------|
| Dashboard | Stats overview, recent orders |
| Products | Add / Edit / Delete / Upload image |
| Categories | Add / Delete categories |
| Offers | Create / Edit / Delete offers with validity dates |
| Orders | View all delivery orders, update status, WhatsApp link |
| Gallery | Upload / Delete images |

---

## 🗃️ Database Tables

| Table | Purpose |
|-------|---------|
| `categories` | Product categories |
| `products` | Product catalogue |
| `offers` | Discount offers linked to products |
| `orders` | Home delivery orders |
| `gallery` | Gallery images |
| `admin_users` | Admin login accounts |

---

## ⚙️ Configuration Reference (`application.properties`)

```properties
# Server port (default 8080)
server.port=8080

# MySQL credentials
spring.datasource.url=...
spring.datasource.username=root
spring.datasource.password=root

# JPA (update = auto-create/update tables)
spring.jpa.hibernate.ddl-auto=update

# File upload limit
spring.servlet.multipart.max-file-size=10MB

# Upload directory (relative to project root)
app.upload.dir=uploads/
```

---

## 🛠️ Troubleshooting

| Issue | Fix |
|-------|-----|
| Port 8080 already in use | Add `server.port=9090` to application.properties |
| DB connection failed | Check MySQL is running and credentials are correct |
| Images not showing | Ensure `uploads/` directory has write permissions |
| Whiteforward error on startup | Check all tables exist; run `schema.sql` manually |
| Login page loops | Clear browser cookies and cache |

---

## 🏭 Production Checklist

- [ ] Change admin password from `admin123`
- [ ] Set `spring.jpa.hibernate.ddl-auto=validate` (not `update`)
- [ ] Use an absolute path for `app.upload.dir` (e.g. `/var/www/uploads/`)
- [ ] Add HTTPS (SSL certificate)
- [ ] Store DB credentials in environment variables, not `.properties`
- [ ] Add a real WhatsApp Pay QR code image in the delivery page

---

## 📝 Tech Stack Summary

```
Spring Boot 3.2      – Application framework
Spring MVC           – Web layer (Controllers)
Spring Data JPA      – Database layer (Repositories)
Spring Security      – Authentication & Authorization
Hibernate            – ORM (Object-Relational Mapping)
MySQL 8              – Relational Database
Thymeleaf            – Server-side HTML templating
Bootstrap 5          – Responsive UI framework
Font Awesome 6       – Icons
Lombok               – Boilerplate reduction
Maven                – Build & dependency management
```
