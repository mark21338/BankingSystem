# BankingSystem
CSCC 21.1 Activity - Technical Code Review II (Banking System)

# BankingSystem

A simple console-based banking program written in Java. It lets a user view an account, deposit money, and withdraw money through a text menu.

This repository is also used for a class activity on the Git/GitHub code review workflow (branching, pull requests, technical review, and regression testing).

## Features

- Display account name and balance
- Deposit money, with validation
- Withdraw money, with validation and an insufficient-balance check
- Safe handling of invalid menu choices and non-numeric input
- Balances shown with 2 decimal places

## Requirements

- Java JDK 8 or higher

## How to Run

```bash
git clone https://github.com/mark21338/BankingSystem.git
cd BankingSystem
javac BankingSystem.java
java BankingSystem
```

## Sample Menu

```
===== BANKING SYSTEM =====
1. Display Account
2. Deposit
3. Withdraw
4. Exit
Enter choice:
```

## Project Structure

| File | Description |
|------|-------------|
| `BankingSystem.java` | Main program (`Account` class and menu/input handling) |
| `CODE_REVIEW.md` | Code review findings documented by the reviewer |
| `README.md` | Project documentation |

## Code Review Summary

The original code was reviewed before any changes were made. The findings are documented in [CODE_REVIEW.md](CODE_REVIEW.md). The main fixes were:

- Descriptive names for variables and methods
- Validation that rejects zero and negative deposit and withdrawal amounts
- Handling of non-numeric input so the program doesn't crash
- Encapsulation: account data moved into a separate `Account` class with private fields
- `BigDecimal` used for money instead of `double`
- Constants and a `switch` statement replacing magic numbers and the if/else chain
- Repeated code moved into helper methods, with consistent formatting and comments

## Team and Roles

| Role | Member | Responsibility |
|------|--------|----------------|
| Developer | mark21338 | Creates and modifies the Java program |
| Code Reviewer | _name / GitHub username_ | Examines the code and provides feedback |
| Tester | _name / GitHub username_ | Executes test cases and checks for regressions |

## Git Workflow

1. The developer creates the repository and uploads the original code.
2. The reviewer documents at least 10 findings in `CODE_REVIEW.md`.
3. The developer fixes the code on the `fix/code-review-issues` branch and opens a Pull Request.
4. The reviewer examines the **Files changed** tab and chooses Comment, Request changes, or Approve.
5. The developer applies any requested corrections, and the tester runs regression tests.

## Test Cases

| Test | Input | Expected Result |
|------|-------|-----------------|
| Display account | 1 | Shows account name and balance |
| Valid deposit | 2, then 500 | Balance increases by 500.00 |
| Zero/negative deposit | 2, then 0 or -50 | Rejected, balance unchanged |
| Valid withdrawal | 3, then 200 | Balance decreases by 200.00 |
| Withdraw more than balance | 3, then 99999 | "Insufficient balance." |
| Negative withdrawal | 3, then -100 | Rejected, balance unchanged |
| Non-numeric input | `abc` | No crash, error message |
| Invalid menu choice | 9 | "Invalid choice." |
| More than 2 decimals | 2, then 1.234 | Rejected |
| Exit | 4 | Program ends |

## Author

mark21338
