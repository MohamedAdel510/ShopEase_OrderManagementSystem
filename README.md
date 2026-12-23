# ShopEase — Order Management System

A menu-driven Java console application built for **ShopEase**, a home and office products store. The system replaces manual paper-based order tracking with an object-oriented application that manages products, orders, simulated payments, and order lifecycle transitions.

---

## Key Features

- **Product Catalog:** View all available products with their base prices and pricing rules (Regular, Bulk with quantity discounts, and Fragile with per-unit packaging fees).
- **Order Management:** Create orders with auto-generated unique IDs (`ORD-1001`, `ORD-1002`, etc.), add or remove items (with automatic quantity merging for duplicate products), and view detailed order summaries.
- **Simulated Payments:** Process payments using three different methods—**Cash on Delivery**, **Card Payment**, and **Wallet Payment**—each with its own fee calculation and approval/decline rules.
- **Order Lifecycle Control:** Enforce strict status transitions (`PENDING` → `PAID` → `SHIPPED` → `DELIVERED`, or `CANCELLED` from `PENDING`/`PAID`) with automatic refund calculation upon cancellation of paid orders.
- **Input Validation & Error Handling:** Graceful handling of invalid inputs and business rule violations without crashing the application.

---

## OOP Concepts & Architecture

This project demonstrates core Object-Oriented Programming principles:

- **Encapsulation:** Private fields with controlled access, defensive copies for collections, and centralized input validation (`tools.Validations`).
- **Abstraction & Inheritance:** An abstract `Product` base class extended by `RegularProduct`, `BulkProduct`, and `FragileProduct`.
- **Interfaces & Runtime Polymorphism:** A `PaymentMethod` interface implemented by `CashOnDelivery`, `CardPayment`, and `WalletPayment`, allowing `Order` to process payments polymorphically without type checking.
- **Enums with Behavior:** `OrderStatus` encapsulates status labels and transition validation rules (`canMoveTo`).
- **Factory Pattern:** `PaymentFactory` handles the instantiation of payment method objects cleanly.

---

## Project Structure

```text
ShopEase/
└── src/
    ├── Main.java                                 # Application entry point
    ├── app/
    │   └── App.java                              # Console menu & user interaction
    ├── store/
    │   └── Store.java                            # Catalog & orders management
    ├── order/
    │   ├── Order.java                            # Order entity & business rules
    │   ├── OrderItem.java                        # Individual order line item
    │   └── OrderStatus.java                      # Order lifecycle enum
    ├── product/
    │   ├── Product.java                          # Abstract product class
    │   ├── RegularProduct.java                   # Standard pricing product
    │   ├── BulkProduct.java                      # Discounted bulk product
    │   └── FragileProduct.java                   # Product with packaging fee
    ├── payment/
    │   ├── PaymentMethod.java                    # Payment interface
    │   ├── CashOnDelivery.java                   # COD payment implementation
    │   ├── CardPayment.java                      # Card payment implementation
    │   ├── WalletPayment.java                    # Mobile wallet implementation
    │   └── paymentFactory/
    │       └── PaymentFactory.java               # Factory for creating payment methods
    └── tools/
        └── Validations.java                      # Shared validation helper methods
```

---

## Prerequisites

- Java Development Kit (JDK): Java 26 (JDK 26).
- No external libraries or frameworks are required (standard JDK only).

---

## How to Compile and Run

1. Open a terminal and navigate to the project root directory (`ShopEase/`).

2. **Compile all Java source files** into the `out` directory:

   - **On Windows (PowerShell / CMD):**
     ```bash
     javac -d out src/Main.java src/app/*.java src/order/*.java src/payment/*.java src/payment/paymentFactory/*.java src/product/*.java src/store/*.java src/tools/*.java
     ```

   - **On macOS / Linux:**
     ```bash
     javac -d out $(find src -name "*.java")
     ```

3. **Run the application:**
   ```bash
   java -cp out Main
   ```

---

## Console Menu Overview

Once running, the application displays the following menu:

```text
===== ShopEase Order Manager =====
1. View products
2. Create new order
3. Add product to order
4. Remove product from order
5. View order details
6. Pay for order
7. Ship order
8. Mark order as delivered
9. Cancel order
10. View all orders
0. Exit
```

---

## Known Limitations & Scope

- **All core requirements are implemented and working.**
- As specified in the assignment scope, all data is stored **in memory** and resets when the program exits (no database or file persistence).
- Payments are simulated; no real payment gateway is connected.