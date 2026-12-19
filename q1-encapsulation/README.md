# dcit201-assignment1-java-22479865

# Question 1: Encapsulation (`MoMoWallet`)

- **Student:** Joasiamah007 (ID: 22479865)
- **Course:** DCIT 201 - Programming I
- **Scope:** Default package (no `package` statements)

## Overview

This folder contains `MoMoWallet.java` and `WalletTest.java` demonstrating encapsulation, input validation, and controlled state transitions for a mobile money wallet.

## Design Rationale

- **Private state (`balance`, `pin`):** Hides internal wallet state from direct modification by external classes.
- **No `setBalance()`:** Prevents arbitrary or negative balance overwrites; balance changes only occur through validated operations (`deposit`, `withdraw`, `transfer`) that enforce limits and transaction counts.
- **No `getPin()`:** Avoids exposing secret credentials; PIN verification happens internally inside operations that require authorization.
- **Risks of a `public balance`:** External callers could bypass checks, set negative/inflated values, skip `DAILY_LIMIT` enforcement, or desynchronize `transactionCount`.

## Validation Rules

- **Phone numbers:** `0\d{9}`
- **PINs:** `\d{4}`

## Compile and Run

Run from `q1-encapsulation`:

```bash
javac *.java
java WalletTest
```
