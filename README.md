# Restaurant Reservation Queue System

## Overview

Lionel needed a system to manage restaurant reservations and waiting customers.
The system needed to seat customers in the same order they joined the waiting
list, support multiple employees handling reservations, and be flexible enough
to work for future restaurant locations.

Since the main rule was **"the first person who joins the queue should be the
first person served"**, I designed the solution using the Queue data structure.
Instead of storing customers in a normal list and manually tracking their order,
I used a proper queue-based approach because it naturally matches the problem.

---

## Why I Used a Queue Instead of a List

The main requirement of this system is **First-In-First-Out (FIFO)** behavior.
A queue is designed exactly for this purpose.

I used `LinkedList` instead of `ArrayList` because removing an element from the
front of an `ArrayList` requires shifting all remaining elements, which takes
O(n) time. In comparison, `LinkedList` allows adding and removing elements from
both ends efficiently with O(1) time complexity.

Although the restaurant may only have hundreds or thousands of customers, using
the correct data structure makes the system cleaner, easier to maintain, and
more scalable.

---

## System Design

The system is divided into two main classes:

### ReservationQueue

`ReservationQueue` represents a single employee's waiting line.

Its responsibilities include:

- Adding customers to the queue
- Serving the next available customer
- Keeping track of served customers
- Managing the queue capacity

This class only focuses on one employee's queue and does not know anything about
other employees.

---

### RestaurantQueueSystem

`RestaurantQueueSystem` manages all employee queues inside the restaurant.

Its responsibilities include:

- Creating and managing multiple employee queues
- Assigning new customers to the correct queue
- Preventing duplicate registrations
- Managing the overall restaurant capacity

This separation makes the system easier to extend. For example, when Ronaldo
joins as a second employee, the system does not require major changes. A new
queue can simply be added to the existing system.

The same idea can be reused if Lionel opens more restaurant locations in the
future. Each location can have its own `RestaurantQueueSystem` instance.

---

## Queue Assignment Strategy

When multiple employees are available, the system needs a way to decide which
queue a new customer should join.

I used a **shortest queue strategy**.

Whenever a new customer registers, the system checks all available employee
queues and assigns the customer to the queue with the fewest people waiting.

This approach keeps the workload balanced between employees.

For example:

- Lionel's queue already has 500 customers.
- Ronaldo joins later as a second employee.
- New customers are assigned to Ronaldo's queue until both queues become balanced.

This is better than a simple round-robin approach because existing differences
between queues are considered.

---

## Preventing Duplicate Registrations

A customer should not be allowed to register in multiple queues.

This rule cannot be handled inside `ReservationQueue` because an individual
queue does not know about other queues. Instead, the responsibility belongs to
`RestaurantQueueSystem`.

I used a `HashSet<Integer>` to store customer IDs that have already registered.

A `HashSet` provides:

- Fast lookup operations (approximately O(1))
- Simple duplicate detection
- Efficient handling even when the number of customers increases

Before adding a customer, the system checks whether their ID already exists in
the set. If it does, the registration request is rejected.

---

## Testing Strategy

I tested the system at different levels to make sure each part works correctly.

### Unit Testing

Individual classes were tested separately:

- `Person`
- `ReservationQueue`
- `RestaurantQueueSystem`

This helps identify exactly where a problem occurs when a test fails.

---

### Integration Testing

I also created an integration test that follows the actual restaurant scenario:

1. 500 customers join Lionel's queue.
2. Lionel serves some customers.
3. Ronaldo joins as another employee.
4. Additional customers register.
5. The system verifies that both queues continue working correctly.

This ensures that the complete system works properly when all components interact
together.

---

## Boundary Testing

For system limits, I used boundary value testing.

Instead of only testing normal cases, I tested:

- One value below the limit
- The exact limit
- One value above the limit

For example:

- Queue capacity
- Maximum restaurant customers
- Duplicate registration attempts

These tests help detect common mistakes such as incorrect comparisons or
off-by-one errors.

---

## Possible Improvements

One improvement I would make in a production-level system is updating the
`Person` class to override `equals()` and `hashCode()` methods.

Currently, duplicate checking is done by comparing customer IDs manually. This
works for this project, but allowing `Person` objects to define their own
equality rules would make the class more reliable and easier to use in other
parts of the application.

Other possible improvements could include:

- Storing customer information in a database
- Adding reservation time tracking
- Supporting multiple restaurant locations
- Adding a notification system when tables become available

---

## Conclusion

This project demonstrates how choosing the correct data structure can simplify
software design. By using queues, separating responsibilities between classes,
and applying proper testing strategies, the system can handle the current
restaurant requirements while remaining flexible for future growth.