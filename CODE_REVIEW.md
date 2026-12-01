# Code Review: BankingSystem.java

| | |
|---|---|
| **Project** | BankingSystem |
| **File reviewed** | BankingSystem.java (original version) |
| **Reviewer** | _Earl Malubay / EarlMalubs_ |
| **Developer** | mark21338 |
| **Date** | _date_ |

## Summary

The original program works for the normal case (valid numbers, valid choices), but it has problems with validation, input handling, encapsulation, and code organization. A user can enter a negative amount and change the balance in the wrong direction, and typing text into the menu crashes the program. Account data is also open to any code in the program. **17 findings** are documented below, before any corrections were made.

## Findings

| # | Category | Location | Issue | Severity | Suggested Fix |
|---|----------|----------|-------|----------|---------------|
| 1 | Naming conventions | `deposit(double a)`, `withdraw(double a)` | The parameter name `a` doesn't describe what it holds. | Low | Rename to `amount`. |
| 2 | Naming conventions | `sc`, `display()` | `sc` is an unclear abbreviation, and `display()` doesn't say what it displays. | Low | Use `scanner` and `displayAccount()`. |
| 3 | Logical errors | `deposit()` | Zero and negative deposits are accepted. Depositing -500 reduces the balance. | High | Reject amounts <= 0. |
| 4 | Input validation | `withdraw()` | A negative amount passes `a <= balance` and increases the balance. A zero withdrawal is accepted too. | High | Check `amount > 0` before the balance check. |
| 5 | Exception handling | `sc.nextInt()`, `sc.nextDouble()` in `main()` | Non-numeric input such as `abc` throws `InputMismatchException` and crashes the program. | High | Catch the exception or validate the input before reading. |
| 6 | Exception handling | `main()` | If input ends unexpectedly (EOF), a `NoSuchElementException` is thrown. | Medium | Check `hasNext()` before reading. |
| 7 | Encapsulation | `static String accountName`, `static double balance` | The fields are package-private and static, so any class can read or change the balance directly. | High | Make the fields `private` and use an `Account` class with getters. |
| 8 | Security | Account data | Account data is unprotected, there is no authentication, and there is no record of transactions. | Medium | Restrict access to the data, and consider a PIN and a transaction log. |
| 9 | Software reliability | `double balance` | Floating-point types cause rounding errors with money (for example, 0.1 + 0.2). | Medium | Use `BigDecimal` or store cents as a `long`. |
| 10 | Software reliability | Whole program | Nothing prevents invalid states. `nextDouble()` accepts NaN and Infinity, which corrupt the balance. | High | Validate amounts and enforce the rules in one place. |
| 11 | Maintainability | Entire class | Account data, business logic, and the user interface are all in one class, so the logic can't be reused or unit tested on its own. | Medium | Separate into an `Account` class and a menu/UI class. |
| 12 | Maintainability | `main()` | Menu options use magic numbers (1 to 4) in a long if/else-if chain. | Low | Use named constants and a `switch`. |
| 13 | Maintainability | `deposit()`, `withdraw()` | These methods print messages themselves instead of returning a result, which mixes logic with output. | Medium | Return a boolean and let the calling code print. |
| 14 | Code formatting | `deposit()`, `withdraw()`, `main()` | There are inconsistent blank lines at the start of methods and blocks, and no comments explaining the code. | Low | Apply consistent formatting and add comments. |
| 15 | Code formatting | `main()` | `double amount` is declared and read identically in two branches (duplicated code), and `choice = 0` is initialized unnecessarily. | Low | Move repeated logic into helper methods such as `readAmount()`. |
| 16 | Logical errors | `display()`, `deposit()`, `withdraw()` | Balances are printed as raw doubles (`1000.0`, or `1.0E7` for large values) instead of currency format. | Low | Format with two decimal places. |
| 17 | Testing | Whole project | There are no test cases. | Medium | Add test cases (see below). |

## Missing Test Cases

- Display the account: expected name and balance
- Deposit a valid amount (e.g. 500): balance increases correctly
- Deposit 0 and a negative amount: should be rejected
- Withdraw less than, equal to, and more than the balance
- Withdraw 0 and a negative amount: should be rejected
- Non-numeric input at the menu and at the amount prompt: should not crash
- Menu choice outside 1 to 4: should show "Invalid choice."
- Decimal precision (e.g. 0.1 + 0.2, or 1.234): handled correctly
- Exit option: program ends cleanly

## Priority Fixes

1. **High:** findings 3, 4, 5, 7, and 10 (invalid transactions, crashes, and unprotected data)
2. **Medium:** findings 6, 8, 9, 11, 13, and 17
3. **Low:** findings 1, 2, 12, 14, 15, and 16

## Conclusion

**Recommendation: changes required.** The program must be corrected before it can be approved. The developer should fix all high-severity findings and verify the changes with the test cases above.
