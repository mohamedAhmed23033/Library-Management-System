# Library Management System

Java Swing library management system using 5 design patterns and SOLID principles

A desktop application for running a small library, written in Java with a Swing interface. It applies five design patterns and is organised around the SOLID principles.

## Project Idea

A librarian can use one window to:

- Add books in three categories, each with its own borrowing period: Software Engineering (14 days), Management (10 days) and Artificial Intelligence (7 days).
- Register users as **Regular User** (up to 3 borrowed books) or **Admin** (up to 10).
- Borrow a book, with optional paid add-ons: 7 extra days ($10) and a protective cover ($5).
- Print a receipt for every borrowing.
- Return a book, with a fine of $5 for each overdue day.
- Generate a library report that only Admin users can see.

## Design Patterns

| Pattern | Type | Classes |
|---|---|---|
| Singleton | Creational | `Logger`, `DatabaseConnection` |
| Factory | Creational | `BookFactory`, `UserFactory` |
| Decorator | Structural | `BorrowService`, `BasicBorrowService`, `BorrowDecorator`, `ExtendedPeriodDecorator`, `GiftWrapDecorator` |
| Proxy | Structural | `LibraryReport`, `RealLibraryReport`, `LibraryReportProxy` |
| Adapter | Structural | `ReceiptPrinter`, `ThermalPrinterAdapter`, `LegacyThermalPrinter` |

### 1. Singleton

**Where:** `Logger` and `DatabaseConnection`. Each has a private constructor and a static `getInstance()` method that uses double-checked locking.

**Why:** The whole application should write to one log and share one database connection. Creating several would split the log and waste connections.

### 2. Factory

**Where:** `BookFactory.createBook(...)` and `UserFactory.createUser(...)`, called from `LibraryFrame`. This is the Simple Factory form: one static method chooses the class to create.

**Why:** The interface passes the selected category or role as text and receives a ready `Book` or `User`. It does not need to know the concrete classes, and required-field checks stay in one place.

### 3. Decorator

**Where:** `LibraryFrame.handleBorrow()` starts with a `BasicBorrowService` and wraps it according to the selected checkboxes:

```java
BorrowService service = new BasicBorrowService();
if (extendPeriodCheck.isSelected()) {
    service = new ExtendedPeriodDecorator(service);
}
if (giftWrapCheck.isSelected()) {
    service = new GiftWrapDecorator(service);
}
```

**Why:** Add-ons can be combined freely without writing a class for every combination. For example, a Software Engineering book with both add-ons gives 14 + 7 = 21 days and a fee of $10 + $5 = $15.

### 4. Proxy

**Where:** `LibraryReportProxy` stands in front of `RealLibraryReport`. Both implement `LibraryReport`.

**Why:** The report is confidential. The proxy checks the user's role first and refuses anyone who is not an Admin. It creates the real report only when it is needed, and keeps the result if the same proxy object is asked again.

### 5. Adapter

**Where:** `ThermalPrinterAdapter` implements `ReceiptPrinter` and calls `LegacyThermalPrinter`.

**Why:** The application expects `printReceipt(details)`, but the old printer class only offers `outputRawSlip(header, body)`. The adapter translates between them, so the old class is reused without being changed.

## SOLID Principles

### S: Single Responsibility Principle

**Where:** `Logger` only records messages, `BookFactory` only creates books, `RealLibraryReport` only builds the report, and `LibraryReportProxy` only controls access to it.

**Why:** Each of these classes has one reason to change, so an edit in one place is less likely to break another.

### O: Open/Closed Principle

**Where:** The borrowing add-ons. A new add-on is a new class that extends `BorrowDecorator`; `BasicBorrowService` and the existing decorators stay as they are.

**Why:** New behaviour is added by extension instead of by editing working calculations.

### L: Liskov Substitution Principle

**Where:** `SoftwareEngineeringBook`, `ManagementBook` and `ArtificialIntelligenceBook` can each be used wherever a `Book` is expected. The same is true of `AdminUser` and `RegularUser` for `User`.

**Why:** `LibraryFrame` handles all books and users the same way, without checking their concrete type.

### I: Interface Segregation Principle

**Where:** Small, focused interfaces: `ReceiptPrinter` and `LibraryReport` have one method each, and `BorrowService` has three closely related methods.

**Why:** No class is forced to implement methods it does not need.

### D: Dependency Inversion Principle

**Where:** `BorrowDecorator` receives a `BorrowService` interface in its constructor. `LibraryFrame` stores its printer as a `ReceiptPrinter`, not as a specific printer class.

**Why:** The code depends on abstractions, so an implementation can be replaced with little change to the code that uses it.

## Project Structure

```
src/library/
├── ui/          Main, LibraryFrame
├── model/       Book, User and their subclasses
├── factory/     BookFactory, UserFactory
├── decorator/   Borrowing service and add-ons
├── proxy/       Library report and its access control
├── adapter/     Receipt printing
├── logger/      Logger
└── db/          DatabaseConnection
```

## How to Run

Requires JDK 8 or later.

**NetBeans:** choose *File > Open Project*, select the project folder, then press *Run*.

**Command line (from the project folder):**

```
javac -d out -sourcepath src src/library/ui/Main.java
java -cp out library.ui.Main
```

Sample data is loaded at startup: books `B1` and `B2`, regular user `U1` and admin `U2`. Enter `U1` and then `U2` in *Admin Report (Proxy)* to see the access check.

## Data Storage

Books, users and borrowings are kept in memory and reset when the application closes. `DatabaseConnection` tries to connect to a local MySQL database at startup; if none is available, the application logs a message and continues normally.
