# E-Commerce Product and Order Management System

A console-based Java application that manages physical, digital and subscription products, customers, shopping carts, discounts, payments, delivery and order receipts.



---

## Features

- Register customers and look them up by ID
- Add physical, digital and subscription products to a catalogue
- Display product details and calculated prices
- Create shopping carts with quantities and totals
- Apply discounts (none, or a percentage)
- Pay with two methods: card and mobile money
- Choose a delivery method: home delivery, pickup station or digital delivery
- Reject checkout on an empty cart
- Print an order receipt with the subtotal, discount, delivery fee and total

## OOP concepts used

| Concept | Where it appears |
|---|---|
| **Inheritance** | `PhysicalProduct`, `DigitalProduct` and `SubscriptionProduct` extend the abstract class `Product` |
| **Polymorphism** | One list of `Product` holds all three types, and each prices itself differently through `calculatePrice()` |
| **Interfaces** | `PaymentMethod`, `DeliveryMethod` and `DiscountPolicy`, each with several implementations |
| **Encapsulation** | Private attributes with getters; `final` where values shouldn't change |
| **Abstraction** | `Product` is abstract and declares `calculatePrice()`, `getDetails()` and `needsShipping()` |
| **Composition** | `ShoppingCart` holds `CartItem`s; `Order` holds a customer, cart, discount, delivery and payment method |

## Project structure

```
Products        Product (abstract), PhysicalProduct, DigitalProduct, SubscriptionProduct
People & lists  Customer, CustomerRegistry, ProductCatalogue
Cart            CartItem, ShoppingCart
Discounts       DiscountPolicy (interface), NoDiscount, PercentageDiscount
Payment         PaymentMethod (interface), CardPayment, MobileMoneyPayment
Delivery        DeliveryMethod (interface), HomeDelivery, PickupStation, DigitalDelivery
Orders          Order (totals, checkout, receipt)
Demo            Main
```

## Pricing rules

- **Physical product:** base price, plus 5,000 if the weight is over 10 kg
- **Digital product:** base price
- **Subscription product:** monthly price × number of months
- **Delivery fees:** home delivery 1,500, pickup station 500, digital delivery 0
- **Order total:** subtotal − discount + delivery fee

## Requirements

- Java JDK 17 or later (check with `java -version`)

## How to run

1. Download or clone the repository.
2. Open a terminal in the project folder.
3. Compile all the files:

```
javac *.java
```

4. Run the demo:

```
java Main
```

(In VS Code you can also open `Main.java` and press **Run**.)

## What the demo shows

`Main` walks through a complete scenario:

1. Creates a physical product, a digital product and a subscription
2. Registers a customer and finds them by ID
3. Adds products to the catalogue and prints them with one loop (**polymorphism**)
4. Builds a cart and prints its items and total
5. Tests both discount rules and both payment methods, including a failed payment
6. Prints delivery fees
7. Checks out an order and prints the receipt
8. Tries to check out an **empty cart**, which is refused

### Sample receipt

```
------Receipt------
Customer: Tatiana
Product: laptop, Quantity: 2, Subtotal: 60000.0
Product: Netflix, Quantity: 1, Subtotal: 12000.0
Delivery method: Home delivery to Nairobi
Subtotal: 72000.0
Delivery Fee: 1500.0
Discount: 7200.0
Total: 66300.0
```

## Test cases covered

| Test | Expected result |
|---|---|
| Three product types in one list | Each prints its own details and price |
| 10% discount on 60,000 | 6000.0 |
| Payment of 60,000 by card | Success, then `true` |
| Payment of 0 by mobile money | `Payment Declined`, then `false` |
| Checkout with items (72,000, 10% off, 1,500 delivery) | 66,300.0 |
| Checkout with an empty cart | `Cart is empty`, then `false` |

 Known limitations

- Console only, with no GUI or database
- Payments are simulated, with no real card or mobile money processing
- Money is stored as `double`, and a production system would use `BigDecimal`
- Stock levels are not reduced after an order
- Customers and orders are not saved between runs

Possible improvements

- Reduce stock after a successful order
- Add input validation, for example rejecting a negative price
- Save customers and orders to a file or database
- Add more payment, delivery and discount types
- Add automated unit tests

## UML diagram
<img width="1367" height="1030" alt="image" src="https://github.com/user-attachments/assets/37bfd838-20fe-4e26-8160-4c552aa015db" />


