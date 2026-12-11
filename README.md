
# CepSepet — Android Product Management Application

CepSepet is a native Android application developed using Java and XML in Android Studio. The project was created as part of the Mobile Application Development course at Yozgat Bozok University.

The application demonstrates local database management, user authentication, CRUD operations, dynamic product listing, and Android user interface development.

## Key Features

### User Authentication
- User registration and login.
- Local user account management.
- PBKDF2-based password hashing with salt.
- Password visibility toggle.

### Product Management
- Create, read, update, and delete (CRUD) operations.
- Product name, stock quantity, price, and category management.
- Local SQLite database integration.
- Automatic initialization with 10 sample products.

### Search and Filtering
- Product search by name.
- Category-based filtering.
- Combined search and category filtering.
- Dynamic product listing using RecyclerView.

### User Interface and Navigation
- XML-based Android user interfaces.
- Card-based product listing.
- Navigation drawer with fragment-based screens.
- Home, My Account, Contact, Privacy Policy (KVKK), and Logout sections.
- Automatic product list refresh when returning to the home screen.

---

## Technology Stack

| Technology | Purpose |
|---|---|
| Java | Application and business logic |
| XML | User interface design |
| SQLite | Local relational database |
| SQLiteOpenHelper | Database creation and management |
| SharedPreferences | Local user data storage |
| PBKDF2 | Password hashing |
| RecyclerView | Dynamic product listing |
| Adapter | Data binding and list management |
| Fragment | Modular screen management |
| DrawerLayout | Navigation drawer |
| Android Studio | Development environment |
| Gradle | Build and dependency management |

---

## Application Architecture

The application separates user interface components, product data management, and local user authentication.

```mermaid
flowchart TD
    A[User] --> B[Android Application]
    B --> C[Authentication]
    B --> D[Product Management]
    B --> E[Home Screen]
    C --> F[SharedPreferences]
    D --> G[SQLite Database]
    G --> H[RecyclerView Adapter]
    H --> E
```

### Data Management

The application uses two local storage mechanisms:

- **SharedPreferences:** Stores local user account information.
- **SQLite:** Stores structured product records and handles CRUD operations.

The product list is refreshed when the user returns to the home screen, ensuring that recently added, updated, or deleted products are displayed.

---

## Application Workflow

1. The user creates a local account and logs in.
2. Available products are displayed on the home screen.
3. Products can be searched by name or filtered by category.
4. The Product Management screen allows users to add, update, or delete products.
5. Returning to the home screen refreshes the product list.

---

## Getting Started

### Prerequisites

- Android Studio
- Android SDK
- Git
- Android emulator or physical Android device

### 1. Clone the Repository

```bash
git clone https://github.com/YukselTerlemezoglu/CepSepet-Android.git
cd CepSepet-Android
```

### 2. Open the Project

Open the project directory in Android Studio.

### 3. Synchronize Gradle

Allow Android Studio to complete Gradle synchronization and install any required Android SDK components.

### 4. Run the Application

Select an Android emulator or connect a physical Android device with USB debugging enabled.

Click the **Run** button in Android Studio to build and launch the application.

---

## Data Storage and Security

- Product records are stored locally using SQLite.
- User account information is stored using SharedPreferences.
- Password verification uses salted PBKDF2-based hashes instead of plain-text passwords.
- The application does not require a remote server or external database.

The authentication system is designed for educational, local application use and is not intended as a production-grade online authentication service.

---

## Technical Focus

This project demonstrates practical experience with:

- Native Android development.
- Java and object-oriented programming.
- Relational database management.
- SQL and CRUD operations.
- Local user authentication.
- Password hashing.
- RecyclerView and Adapter implementation.
- Fragment-based navigation.
- Android lifecycle management.
- Search and filtering algorithms.
- Local data persistence.

---

## Project Scope

CepSepet is an educational product management application.

The current version does not include:

- Online shopping or payment processing.
- Shopping cart functionality.
- Remote database synchronization.
- Cloud-based user accounts.
- External backend services.

---

## Project Status

Developed as a university course project with implemented and tested core functionality.

Future improvements may include additional features, interface enhancements, and backend integration.

---

## Author

**Yüksel Terlemezoğlu**

Computer Engineering Student at Yozgat Bozok University.

Interested in Artificial Intelligence, Backend Development, and Software Engineering.

- [GitHub](https://github.com/YukselTerlemezoglu)
- [LinkedIn](https://www.linkedin.com/in/yukselt/)
