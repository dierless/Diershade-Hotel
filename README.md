# dierhotel - 4. Room Reservation System

IT-OOPROG21 Final Project

> Version 1 (testing version). Not all features and OOP concepts are included yet.

## Members and Section

| Member | Section |
| --- | --- |
| Demecillo, Drake | BSIT-2E |
| Rosal, Rudee | BSIT-2E |

## Features

- Menu-driven console program that repeats until the user chooses Exit
- 6 sample rooms stored in an array
- **[1] View rooms**: room number, type, capacity, rate per night and status (Vacant / Reserved)
- **[2] Reserve a room**: enter a room number to turn a Vacant room into Reserved

Not yet added: guest name, guests and nights, total cost, check out, welcome message and the remaining 6 rooms.

### Cost rules

Not yet added.

### Input checks

The program shows a message instead of crashing when the user enters:

- A wrong menu number or letters instead of numbers
- An unknown room number
- A room that is already reserved

## How to Run

Requires the JDK (Java 17 or newer recommended). Open a terminal in the project folder, then:

```
javac *.java
java ReservationApp
```

## Sample Run

```
dierhotel
[1] View rooms  [2] Reserve a room  [0] Exit
Choose: 2
Enter room number: 101
Room 101 is now Reserved.

dierhotel
[1] View rooms  [2] Reserve a room  [0] Exit
Choose: 2
Enter room number: 101
Room 101 is already reserved.

dierhotel
[1] View rooms  [2] Reserve a room  [0] Exit
Choose: 1
Room  Type             Cap       Rate   Status
101   Standard Single  1       800.00   Reserved
102   Standard Double  2      1200.00   Vacant
103   Standard Twin    2      1300.00   Vacant
201   Deluxe King      2      2500.00   Vacant
202   Deluxe Twin      3      2800.00   Vacant
203   Deluxe Family    4      3500.00   Vacant
```

## OOP Concepts Used

| Concept | Where |
| --- | --- |
| Classes and constructors | `Room` constructor, e.g. `new Room(101, "Standard Single", 1, 800)` in `ReservationApp` |
| Encapsulation | Private fields in `Room`; status changes only through `reserve()` |
| Inheritance and abstraction | Not yet added |
| Polymorphism | Not yet added |
| Interfaces | Not yet added |
| Program logic | Array of rooms, methods, if/else, while and for loops, and input checks in `ReservationApp` |

## Class Diagram

```mermaid
```

## Files

| File | Purpose |
| --- | --- |
| `Room.java` | Room class with private fields, constructor, `reserve()` and `displayInfo()` |
| `ReservationApp.java` | Main class: sample rooms, menu, view and reserve flow, input checks |

## Member Contributions

| Member | Files / methods |
| --- | --- |
| Demecillo, Drake | `Room.java`, `ReservationApp.java` |
| Rosal, Rudee |

## Submission

- Repository URL: https://github.com/dierless/dierhotel
- Final commit link:
- Deadline: December 10, 2026, 8:00 PM (Philippine time)
