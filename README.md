# E-Commerce Order Processing Engine: Design Patterns Demo

This project is a streamlined, single-file Java application demonstrating how to effectively combine four classic "Gang of Four" design patterns to build a flexible, scalable E-Commerce Order Processing Engine.

By running this code, you will see how the **Template**, **Strategy**, **Decorator**, and **Factory** patterns work together to handle complex business logic without messy `if/else` chains.

---

## 🏗️ Architecture Overview

The scenario models an e-commerce checkout system that handles different item types, payment methods, and notification preferences:

1.  **Template Method Pattern:** Defines the strict, unchangeable sequence of processing an order (`validate -> prepare -> pay -> notify`). Subclasses (`PhysicalOrderProcessor` and `DigitalOrderProcessor`) implement the specific details for different item types.
2.  **Strategy Pattern:** Extracts the payment logic so that `PayPalPayment` and `CreditCardPayment` can be swapped dynamically at runtime without altering the core processing logic.
3.  **Decorator Pattern:** Allows notifications to be stacked dynamically. A base `EmailNotifier` can be wrapped inside an `SMSNotifier` and a `SlackNotifier` based on the customer's preferences at checkout.
4.  **Factory Pattern:** Centralizes the messy creation logic. The `OrderProcessorFactory` takes the raw order data and user preferences, wires all the appropriate Strategies and Decorators together, and returns a fully assembled, ready-to-use Template processor.

---

## ⚙️ Prerequisites

To run this code, you only need one thing installed on your machine:

- **Java Development Kit (JDK):** Version 8 or higher.
  - _To check if you have Java installed, open your terminal/command prompt and type: `java -version`_

---

## 🚀 How to Run the Code

For the sake of simplicity and easy sharing, this entire application is consolidated into a single file named `EcommercePatterns.java`.

### Option 1: Running via Terminal / Command Prompt (Recommended)

1. **Download or save the file:** Ensure the code is saved in a file named exactly `EcommercePatterns.java`.
2. **Open your terminal:** Navigate to the folder where you saved the file.
   ```bash
   cd path/to/your/folder
   ```
3. **Compile the Java file:** Run the Java compiler command. This will generate the necessary `.class` files.
   ```bash
   javac EcommercePatterns.java
   ```
4. **Run the application:** Execute the compiled main class.
   ```bash
   java EcommercePatterns
   ```

### Option 2: Running via VS Code

1. Install the **Extension Pack for Java** in VS Code.
2. Open `EcommercePatterns.java` in the editor.
3. Scroll down to the `public class EcommercePatterns` section at the very bottom of the file.
4. Click the small **Run** text that appears directly above the `public static void main(String[] args)` method.

### Option 3: Running via IntelliJ IDEA / Eclipse

1. Create a new Java project.
2. Create a new class named `EcommercePatterns`.
3. Paste the entire provided code into this file, replacing any auto-generated code.
4. Click the green **Play/Run** button next to the `main` method.

---

## 📋 Expected Output

When you run the script, you should see two distinct e-commerce scenarios processed in your console, proving that the dynamic dependencies were injected correctly:

```text
[Factory] Assembling system dependencies...

--- Starting Order Processing for Order #1001 ---
[Template Step] Validating physical shipping address and box dimensions.
[Template Step] Reserving inventory, printing shipping label, and boxing item.
[Strategy] Processing $1250.00 via Credit Card.
[Decorator Base] Sending Email: Order #1001 has been successfully processed.
[Decorator Extension] Sending SMS: Order #1001 has been successfully processed.
--- Order #1001 Processing Complete ---

[Factory] Assembling system dependencies...

--- Starting Order Processing for Order #2002 ---
[Template Step] Validating user email address and account status.
[Template Step] Generating software license key and preparing download links.
[Strategy] Processing $59.99 via PayPal.
[Decorator Base] Sending Email: Order #2002 has been successfully processed.
[Decorator Extension] Sending SMS: Order #2002 has been successfully processed.
[Decorator Extension] Sending Slack ping: Order #2002 has been successfully processed.
--- Order #2002 Processing Complete ---
```
