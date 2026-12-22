# Question 4: Abstraction (Student Notification Service)

- **Student:** Joasiamah007 (ID: 22479865)
- **Course:** DCIT 201 - Programming I
- **Scope:** Default package (no `package` statements)

## Compile and Run

```bash
javac *.java
java NotificationTest
```

## Instantiating `Notification`

Compiler error:

```text
error: Notification is abstract; cannot be instantiated
```

Explanation: `Notification` is declared `abstract` because it defines incomplete contract methods (`getChannel()`, `isValidRecipient()`, `getCost()`), so Java prevents direct instantiation.

## Abstract Class vs. Interface

- **`Notification` (abstract class):** Holds shared state (`recipient`, `message`), constructors, getters, and the `final` template method `send()` that subclasses inherit directly.
- **`Schedulable` (interface):** Represents an optional capability (`schedule(String dateTime)`) that only some channels support (`SmsNotification` and `EmailNotification`, not `PushNotification`), avoiding forcing scheduling onto every notification type.
