# Java Console ATM

A simple console-based ATM application written in Java to practice core concepts such as loops, conditionals, methods, and package structure.

## Features

- **PIN Verification:** Allows up to 3 attempts to enter the correct PIN (default: `1234`) before blocking the card.
- **Check Balance:** Displays the current account balance (starts at `1000`).
- **Withdraw:** Deducts the entered amount from the balance with checks for zero, negative numbers, and insufficient funds.
- **Deposit:** Adds the entered amount to the balance with basic input validation.

## Project Structure

- `com.bob.jira1.Main` - Handles the main menu loop and user interaction.
- `com.bob.jira1.service.AtmService` - Contains the PIN check and balance calculation methods.
- `com.bob.jira1.ui.AtmMenu`
## How to Run

1. Clone the repository:
   ```bash
   git clone https://github.com
   ```
2. Open the project in IntelliJ IDEA or any Java IDE.
3. Run `Main.java`.

## Notes

I plan to update and improve this project as I learn new Java topics like arrays and OOP.
