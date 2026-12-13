# Banking System Simulation

A console-based Java banking simulation developed as part of an Object-Oriented Programming course in Information Systems.

## Features

- Checking accounts with overdraft and per-request loan limits
- Savings accounts and student savings accounts with simple interest
- Deposits and withdrawals with basic amount and balance validation
- Account lookup, account listing, total balances and aggregate interest calculations

## Object-oriented design

`Account` is an abstract base class. `CheckingAccount` and `SavingAccount` extend it, and `StudentSavingAccount` extends `SavingAccount`. The `Loanable` and `InterestBearing` interfaces define capabilities. `BankingSystem` manages a collection of accounts, while `Main` runs a sample scenario.

## Run locally

Install a JDK. From the repository root, run:

```sh
javac -encoding UTF-8 -d out src/*.java
java -cp out Main
```

The sample creates four accounts and prints account information, withdrawal capacity, two years of simple interest and total balances. Some console messages and source comments are in Hebrew, as in the original coursework.

## Scope

This is an educational simulation, not production banking software. It uses `double` for amounts and in-memory storage; it does not implement real financial transactions, persistent storage, or authentication. The loan limit applies to each request, rather than cumulative outstanding loans. Duplicate account IDs and non-finite numeric inputs are not currently rejected.

Tested with Java 21.
