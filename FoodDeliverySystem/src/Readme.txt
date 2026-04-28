Food Delivery System
TechStack JAVA OOPS LLD

This project is a console-based Java application that simulates a basic food delivery workflow, including restaurant search, cart management, order placement, payment, and delivery assignment.
It is designed to demonstrate low-level design principles, structured code organization, and handling of real-world scenarios such as failures, cancellations, and availability issues.

 Structure

model/      → Entities (Customer, Order, Restaurant, etc.)
service/    → Business logic
ui/         → Entry point (Main.java)


Features

Search restaurants by cuisine or location
Browse menu and add items to cart
Calculate subtotal, tax, and delivery fee
Apply promo codes
Place order with unique ID
Payment processing with retry option
Restaurant accept/reject flow
Delivery partner assignment
Basic order tracking

Edge Case Handling

Restaurant unavailable → shows open time
Item out of stock → substitution or partial refund
No delivery partner → queue or cancel with refund
Payment failure → retry without losing cart
Restaurant rejects order → full refund
Delivery partner cancels → reassignment
Invalid address → validation before payment
Cancel after preparation → partial refund



How to Run

bash
javac Main.java
java Main



Notes

This is a console-based implementation focused on logic and design.
No external libraries or frameworks are used.

