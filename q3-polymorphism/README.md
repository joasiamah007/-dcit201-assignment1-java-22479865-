# Question 3: Polymorphism (Staff Payroll)

- **Student:** Joasiamah007 (ID: 22479865)
- **Course:** DCIT 201 - Programming I
- **Scope:** Default package (no `package` statements)

## Compile and Run

```bash
javac *.java
java PayrollTest
```

## Compile-Time vs. Run-Time Polymorphism

- **Compile-time polymorphism (method overloading):** `Payroll.calculateBonus(Employee e)` and `Payroll.calculateBonus(Employee e, double percent)` are resolved by the compiler using parameter types and count.
- **Run-time polymorphism (method overriding):** `calculatePay()`, `getRole()`, and `toString()` are resolved dynamically at runtime based on the actual object type.

## Why `Employee[]` Prints the Correct Role

Even though the array type is `Employee[]`, Java uses dynamic method dispatch. Because `Employee.toString()` calls `getRole()` and `calculatePay()` instead of reading fields directly, each subclass's overridden method runs for its own instance.
