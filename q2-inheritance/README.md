# Question 2: Inheritance (Transport Fares)

- **Student:** Joasiamah007 (ID: 22479865)
- **Course:** DCIT 201 - Programming I
- **Scope:** Default package (no `package` statements)

## Class Hierarchy

```text
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```

## Compile and Run

```bash
javac *.java
java VehicleTest
```

## Output

Reg: GR-1234-24 | Capacity: 15 | Route: Circle - Madina | Fare (20.0 km): 21.0
Reg: GW-4410-23 | Capacity: 4 | A/C: Yes | Fare (20.0 km): 288.0
Reg: GT-9021-24 | Capacity: 49 | Company: STC | Fare (20.0 km): 750.0
Reg: GE-7788-25 | Capacity: 36 | Company: VIP Jeoun | Wi-Fi: Yes | Fare (20.0 km): 1800.0

## Overriding `getRegistrationNumber()` in `Taxi`

Compiler error:

```text
error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
  overridden method is final
```

Explanation: `getRegistrationNumber()` is declared `final` in `Vehicle`, so subclasses cannot override it or alter a vehicle's registration number.
