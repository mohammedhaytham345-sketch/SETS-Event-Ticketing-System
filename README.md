# SETS-Event-Ticketing-System
# SETS: Smart Event Ticketing & Reservation System

A small ticket booking system written in **pure Java** (no external libraries) for the Object-Oriented Programming course at Badr University in Assiut.

A customer books tickets for an event, gets a discount, pays, can cancel and get a refund, and receives notifications. The main idea: **to add something new (an event, a discount, a payment method), you add a new class. You never edit the old ones.**

## Features

- Three event types (`Concert`, `Conference`, `SportsMatch`), each with its own ticket price formula
- Discounts: none, percentage, fixed amount
- Payments: credit card, wallet, cash (cash cannot be refunded)
- Refund policies: full or half
- Notifications: email or SMS (printed to the console)
- In-memory booking storage
- Custom exceptions for failed payments and missing bookings

## Project structure

```
src/
├── app/            Main (creates objects and runs the demo)
├── model/          Event, Concert, Conference, SportsMatch, EventCatalog,
│                   Customer, BookingItem, Booking
├── discount/       DiscountStrategy, NoDiscount, PercentageDiscount, FixedAmountDiscount
├── payment/        Payable, Refundable, CreditCardPayment, WalletPayment, CashPayment
├── refund/         RefundPolicy, FullRefundPolicy, HalfRefundPolicy
├── notification/   NotificationChannel, EmailNotification, SmsNotification
├── repository/     BookingRepository, InMemoryBookingRepository
├── service/        BookingService
└── exception/      PaymentFailedException, BookingNotFoundException
```

`BookingService` depends only on interfaces. Changing the payment method, discount, refund policy, notification channel or storage means changing only the objects created in `Main`.

## OOP and SOLID concepts

| Concept | Where |
|---|---|
| Inheritance | `Concert`, `Conference`, `SportsMatch` extend `Event` and reuse its code |
| Encapsulation | Fields are private; setters validate values and throw `IllegalArgumentException` |
| Abstract class | `Event` cannot be instantiated; subclasses implement `calculateTicketPrice()` |
| Polymorphism | `BookingItem` calls `calculateTicketPrice()` on any `Event`, with no `if/else` on the type |
| SRP | Each class has one job (storage, notification, refund calculation, workflow...) |
| OCP | A new discount, event or payment method is a new class; existing classes stay unchanged |
| LSP | Any `Event` subclass can replace `Event` and never returns a negative price |
| ISP | `Payable` and `Refundable` are separate, so `CashPayment` is not forced to implement `refund()` |
| DIP | `BookingService` receives `BookingRepository`, `RefundPolicy` and `NotificationChannel` through its constructor |

`BookingService.cancel(...)` takes a `Refundable`, so passing a `CashPayment` is a **compile-time error**. No `instanceof` is needed.

## How to run

**NetBeans:** open the project, then right-click `Main.java` (package `app`) and choose **Run File** (Shift+F6).

**Command line (JDK 11+):**

```bash
cd src
javac -d ../out */*.java
java -cp ../out app.Main
```

## Demo scenarios

`Main` runs three scenarios on a concert with base price 400.00 and stage fee 100.00 (2 tickets, 10% discount):

1. **Normal booking:** ticket price 500.00, original total 1000.00, total after discount 900.00. Credit card checkout, then cancel with full refund of 900.00. A second cancel throws `IllegalStateException`.
2. **Swap test:** same steps with `WalletPayment`, `HalfRefundPolicy` and `SmsNotification`. Refund is 450.00. Only the objects in `Main` change.
3. **Failed payment:** a wallet with 100.00 is declined, `PaymentFailedException` is thrown, the booking stays unpaid and no message is sent.

Sample output:

```
Ticket price: 500.00

===== Test 1: Normal booking =====
Original total: 1000.00
Total after discount: 900.00
Credit card charged: 900.00
[EMAIL to ahmed@example.com] Booking B1 is paid. Total: 900.00
Paid: true
Refunded to credit card: 900.00
[EMAIL to ahmed@example.com] Booking B1 is cancelled. Refund: 900.00
Cancelled: true
IllegalStateException: Booking B1 is already cancelled
```

## Design notes

- Money is stored as `double`, as required by the course.
- `NotificationChannel.send` takes a `Customer`, so the email channel uses the email address and the SMS channel uses the phone number without any change to `BookingService`.
- Booking state is checked **before** money moves, so a rejected operation never charges or refunds anything.

## Authors

Team members: _add your names here_
