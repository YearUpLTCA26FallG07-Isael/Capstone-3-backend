# Golden Groove Records — Backend API

Golden Groove Records is a full-stack e-commerce application designed for purchasing vinyl records and music-related products. This project was developed as Capstone 3 for the Year Up United Application Development Program.

The backend uses Spring Boot and MySQL to manage products, categories, user accounts, shopping carts, profiles, and orders.

## Frontend Repository

[Golden Groove Records — Frontend]([https://github.com/YearUpLTCA26FallG07-Isael/Capstone-3-frontend](https://github.com/YearUpLTCA26FallG07-Isael/Golden-Groove-Records-frontend))

## Features

- User registration and authentication using JWT.
- Role-based authorization for administrators.
- Category management using CRUD operations.
- Product management and filtering.
- Personalized shopping carts.
- Shopping cart quantity updates and product removal.
- User profile management.
- Order creation and checkout.
- Automatic shopping cart clearing after successful checkout.
- Database persistence using MySQL.

## Technologies Used

- Java
- Spring Boot
- Spring Data JPA
- Hibernate
- Spring Security
- JWT Authentication
- MySQL
- Maven
- Insomnia
- IntelliJ IDEA
- Git and GitHub

## Application Architecture

This project follows a layered architecture to separate application responsibilities and improve maintainability.

```mermaid
flowchart TD
    A[Frontend / Insomnia] --> B[Controller Layer]
    B --> C[Service Layer]
    C --> D[Repository Layer]
    D --> E[(MySQL Database)]
```

### Controller Layer

Handles incoming HTTP requests, calls the appropriate service methods, and returns HTTP responses.

### Service Layer

Contains the business logic, validation, error handling, shopping cart functionality, and order processing.

### Repository Layer

Communicates with the MySQL database using Spring Data JPA.

### Model Layer

Contains the entities and objects representing application data.

### Security Layer

Handles JWT authentication and role-based authorization to protect restricted endpoints.

## Getting Started

### Prerequisites

- Java JDK compatible with the project's Maven configuration
- IntelliJ IDEA
- MySQL Server
- MySQL Workbench
- Maven
- Insomnia

### Installation

1. Clone the backend repository.

```bash
git clone https://github.com/YearUpLTCA26FallG07-Isael/Capstone-3-backend.git
```

2. Open the project in IntelliJ IDEA.
3. Load the Maven dependencies.
4. Execute the supplied Record Shop database creation script in MySQL Workbench.
5. Configure your database connection.
6. Run `ECommerceApplication`.

The API will run at:

```text
http://localhost:8080
```

### Database Configuration

Configure the following environment variables:

| Variable | Value |
|----------|-------|
| DB_NAME | recordshop |
| DB_USERNAME | Your MySQL username |
| DB_PASSWORD | Your MySQL password |

Configure the JWT signing secret securely for your environment. Database credentials and private signing secrets should not be committed to GitHub.

## REST API Endpoints

### Authentication

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | /register | Register a new user |
| POST | /login | Authenticate a user |

### Categories

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | /categories | Retrieve all categories |
| GET | /categories/{id} | Retrieve a category by ID |
| GET | /categories/{id}/products | Retrieve products by category |
| POST | /categories | Create a category |
| PUT | /categories/{id} | Update a category |
| DELETE | /categories/{id} | Delete a category |

Only administrators can create, update, or delete categories.

### Products

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | /products | Retrieve or search products |
| GET | /products/{id} | Retrieve a product by ID |
| POST | /products | Create a product |
| PUT | /products/{id} | Update a product |
| DELETE | /products/{id} | Delete a product |

Products can be filtered using the following parameters:

- Category
- Minimum price
- Maximum price
- Subcategory or genre

Example:

```text
GET /products?cat=1&maxPrice=50
```

### Shopping Cart

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | /cart | Retrieve the current user's cart |
| POST | /cart/products/{productId} | Add a product |
| PUT | /cart/products/{productId} | Update product quantity |
| DELETE | /cart | Clear the shopping cart |

Shopping cart endpoints require authentication. Setting a product's quantity to zero removes it from the cart.

### User Profile

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | /profile | Retrieve the user's profile |
| PUT | /profile | Update the user's profile |

### Orders

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | /orders | Create an order from the shopping cart |

## Database Tables

- users
- profiles
- categories
- products
- shopping_cart
- orders
- order_line_items

## Checkout Process

When a user places an order, the application:

1. Identifies the authenticated user.
2. Retrieves the user's shopping cart.
3. Retrieves their shipping information.
4. Creates a new order in the database.
5. Creates an order line item for each product.
6. Clears the shopping cart after the order is saved.
7. Returns the generated order information.

The checkout process uses `@Transactional` to help maintain database consistency if an operation fails.

## Testing

Insomnia was used to test the REST API endpoints, including:

- Authentication
- Category CRUD operations
- Product filtering and management
- Shopping cart functionality
- User profile updates
- Order creation and checkout
- HTTP response codes

MySQL Workbench was also used to verify database records and changes.

## Future Improvements

- Add customer order history.
- Implement payment processing.
- Add shipping cost calculations.
- Improve inventory validation during checkout.
- Expand automated testing.
- Investigate unresolved product deletion and stock-update test issues.

## What I Learned

Throughout this capstone, I strengthened my understanding of Spring Boot, REST APIs, layered architecture, MySQL, JPA repositories, and JWT authentication.

I also gained experience debugging existing applications, implementing new features, testing API endpoints with Insomnia, and connecting a frontend application to a backend server.

---

## Author

**Isael Castillo**

**Year Up United — Application Development Program**

Capstone 3 — Golden Groove Records
