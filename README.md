# dcit201-assignment1-java-22479865

- **Full Name:** Asiamah Joseph Owereko
- **Student ID:** 22479865
- **Repository:** [https://github.com/joasiamah007/dcit201-assignment1-java-22479865](https://github.com/joasiamah007/dcit201-assignment1-java-22479865)

## How to Run Each Question

### Q1 — Encapsulation (`q1-encapsulation`)
```bash
cd q1-encapsulation && javac *.java && java WalletTest
```

### Q2 — Inheritance (`q2-inheritance`)
```bash
cd q2-inheritance && javac *.java && java VehicleTest
```

### Q3 — Polymorphism (`q3-polymorphism`)
```bash
cd q3-polymorphism && javac *.java && java PayrollTest
```

### Q4 — Abstraction (`q4-abstraction`)
```bash
cd q4-abstraction && javac *.java && java NotificationTest
```

## Output of Each Question

### Q1
```text
Deposit failed: amount must be greater than 0.Withdraw failed: pin does not match with pin.Transfer failed: pin does not match with pin.Withdraw failed: amount exceeds balance of wallet.Withdraw failed: pin does not match with pin.Caught invalid phone error: Phone number must be 10 digits starting with 0.
Kwame Mensah (024****567)| Balance: 2500.0| Withdrawn Today: 3500.0| Transaction Count: 4
Abena Ayisi (054****898)| Balance: 500.0| Withdrawn Today: 0.0| Transaction Count: 1
```

### Q2
```text
Reg: GR-1234-24 | Capacity: 15 | Route: Circle - Madina | Fare (20.0 km): 21.0
Reg: GW-4410-23 | Capacity: 4 | A/C: Yes | Fare (20.0 km): 288.0
Reg: GT-9021-24 | Capacity: 49 | Company: STC | Fare (20.0 km): 750.0
Reg: GE-7788-25 | Capacity: 36 | Company: VIP Jeoun | Wi-Fi: Yes | Fare (20.0 km): 1800.0
```

### Q3
```text
=== Staff Records ===
[STF-001] Ama Mensah (Salaried) - Pay: GHS 4500.00
[STF-002] Kwesi Boateng (Hourly) - Pay: GHS 6387.50
[STF-003] Efua Owusu (Commission) - Pay: GHS 3200.00
[STF-004] Kofi Darko (Intern) - Pay: GHS 1200.00

Total Payroll: GHS 15287.50
Bonus (10%) for Ama Mensah: GHS 450.00
Bonus (15%) for Ama Mensah: GHS 675.00

=== Descriptions ===
Ama Mensah is on a fixed monthly salary of GHS 4500.00.
Kwesi Boateng is an hourly worker who worked 175.0 hours.
Efua Owusu is a commission staff member with GHS 15000.00 in sales.
Kofi Darko is an intern on a fixed stipend of GHS 1200.00.
```

### Q4
```text
=== Sending Notifications ===
[SMS] Sent to 0244123456 | "Quiz 2 is at 10am." | Cost: GHS 0.05
[SMS] Sent to 0559876543 | "Reminder: End-of-semester exam..." | Cost: GHS 0.10
[SMS] Failed to send to '12345': invalid recipient.
[Email] Sent to student@ug.edu.gh | "Lab 4 slides are uploaded." | Cost: GHS 0.00
[Email] Failed to send to 'invalid-email': invalid recipient.
[Push] Sent to tok_98a7b6c5d4 | "New grade posted in SIS." | Cost: GHS 0.00
[Push] Failed to send to 'bad_tok': invalid recipient.
Total Cost (Valid): GHS 0.15

=== Scheduling Valid Schedulable Notifications ===
[SMS] Scheduled for 0244123456 at 2026-12-22 08:30.
[SMS] Scheduled for 0559876543 at 2026-12-22 08:30.
[Email] Scheduled for student@ug.edu.gh at 2026-12-22 08:30.
```

## Answers to "In your README" Questions

- **Q1 (Encapsulation):** Private fields (`balance`, `pin`) protect wallet state from invalid mutations. Removing `setBalance()` ensures balance only changes through validated operations (`deposit`, `withdraw`, `transfer`) that enforce `DAILY_LIMIT` and `transactionCount`, while omitting `getPin()` prevents credential leaks. A `public balance` would allow arbitrary overwrites, negative/inflated values, and bypassed limits.
- **Q2 (Inheritance):** `Vehicle` centralizes `RATE_PER_KM`, `protected baseFare`, and `final getRegistrationNumber()` so registration numbers cannot be altered by subclasses, while `Trotro`, `Taxi` (A/C surcharge), `IntercityBus`, and `VipBus` (1.5x `IntercityBus` fare) specialize fare calculation.
- **Q3 (Polymorphism):** `Employee` defines `calculatePay()` and `getRole()`, allowing `toString()` and `Payroll` utilities to work uniformly across `HourlyEmployee`, `CommissionEmployee`, and `Intern`, with overloaded bonus helpers and pattern-matching `describe`.
- **Q4 (Abstraction):** `Notification` is an abstract class because it holds shared state (`recipient`, `message`) and implements `final send()`, so it cannot be instantiated directly (`new Notification(...)` fails to compile). `Schedulable` is an interface because scheduling is an optional capability (`SmsNotification` and `EmailNotification` implement it; `PushNotification` does not).

## AI Tool Usage Statement

Used an AI assistant to help resolve Git rebase/editor issues, check submission formatting, and structure this README. All Java source files, compilation commands, outputs, and reflection answers were reviewed and verified locally.
