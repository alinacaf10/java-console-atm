# Java Console ATM

A console-based ATM application written in Java using Object-Oriented Programming principles. This project was built to practice core Java concepts, layered package structure, and clean code habits.

## Features

- **Multi-Account Support:** Supports multiple user accounts (`Account` objects), each with its own PIN, balance, and personal transaction history.
- **PIN Verification:** Allows up to 3 attempts to enter a valid PIN before blocking the session.
- **Balance & Transactions:** Check current balance, deposit funds, and withdraw cash with input and balance validations.
- **User-to-User Transfer:** Transfer money to another user by searching their name (case-insensitive) with validation against self-transfers and insufficient funds.
- **Rolling Transaction History:** Keeps track of the last 5 operations (deposits, withdrawals, transfers, and PIN changes) per account.
- **Change PIN:** Allows users to update their 4-digit PIN after confirming their current PIN.
- **Account Switching:** Switch between user accounts without restarting the application.

## Project Structure

- `com.bob.jira1.Main` - Starts the application.
- `com.bob.jira1.model.Account` - Represents a bank account with user details, balance, and transaction history.
- `com.bob.jira1.ui.AtmMenu` - Manages the console menu loop and user interactions.
- `com.bob.jira1.service.AtmService` - Contains business logic for authentication, transactions, transfers, and account updates.

## How to Run

1. Clone the repository:
   ```bash
   git clone https://github.com
   ```
2. Open the project in IntelliJ IDEA or any Java IDE.
3. Run `Main.java`.
4. Test accounts available by default:
   - **Ali** — PIN: `1234`, Initial Balance: `1000`
   - **Farhad** — PIN: `1432`, Initial Balance: `2000`
