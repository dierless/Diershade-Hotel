# Diershade Manor - 4. Room Reservation System

IT-OOPROG21 Final Project

## Members and Section

| Member | Section |
| --- | --- |
| Demecillo, Drake | BSIT-2E |
| Rosal, Rudee | BSIT-2E |

## Features

- Menu-driven console program that repeats until the user chooses Exit
- Welcome banner when the program starts
- Vertical boxed menu
- 12 sample rooms stored in an array (Rooms 104 and 207 start Reserved)
- **[1] View rooms**: "ROOM LIST" title, then room number, type, capacity, rate per night and status (Vacant / Reserved)
- **[2] Reserve a room**: shows the room list first, then asks for room number, guest name, number of guests and number of nights
- **Confirmation**: shows room number, guest name, nights, guests and total, then asks Y/N before reserving
- **Receipt**: boxed reservation receipt after a confirmed reservation
- **[3] Check out**: shows the reserved rooms only, asks for the room number, then asks Y/N before checking out

### Cost rules

Cost = rate x nights + extras by room type

| Room type | Extras |
| --- | --- |
| StandardRoom | Extra bed: PHP 250 per extra guest per night (the first 2 guests are free) |
| DeluxeRoom | Breakfast: PHP 150 per guest per night, plus extra bed: PHP 350 per extra guest per night |

### Input checks

The program shows a message instead of crashing when the user enters:

- A wrong menu number or letters instead of numbers
- An unknown room number
- A room that is already reserved
- A guest count below 1 or above the room capacity
- Nights below 1
- An empty guest name
- A guest name that contains numbers
- An answer other than Y or N at a confirmation
- Check out when no room is reserved, or for a room that is not reserved

## How to Run

Requires the JDK (Java 17 or newer recommended). Open a terminal in the project folder, then:

```
javac app/*.java contracts/*.java rooms/*.java
java app.ReservationApp
```

## Sample Run

```
+----------------------------------------+
|               WELCOME TO               |
|            DIERSHADE MANOR             |
|       Rest well. Stay in style.        |
+----------------------------------------+

+----------------------------------------+
|            DIERSHADE MANOR             |
+----------------------------------------+
| [1] View rooms                         |
| [2] Reserve a room                     |
| [3] Check out                          |
| [0] Exit                               |
+----------------------------------------+
Enter option: 2
+----------------------------------------+
|               ROOM LIST                |
+----------------------------------------+
Room  Type             Cap       Rate   Status
101   Standard Single  1       800.00   Vacant
...
207   Executive Suite  5      5200.00   Reserved (Mr. Diddy)
Enter room number (0 to cancel): 202
Guest name: Leo2
Name cannot contain numbers.
Guest name: Leo
Number of guests: 3
Number of nights: 3

+----------------------------------------+
|          CONFIRM RESERVATION           |
+----------------------------------------+
| Room number : 202 (Deluxe Twin)        |
| Guest name  : Leo                      |
| Nights      : 3                        |
| Guests      : 3                        |
| Total       : PHP 10,800.00            |
+----------------------------------------+
Confirm reservation? (Y/N): y

+----------------------------------------+
|          RESERVATION RECEIPT           |
+----------------------------------------+
| Room        : 202 (Deluxe Twin)        |
| Guest       : Leo (3 guest/s)          |
| Room cost   : PHP 8,400.00             |
| Extras      : PHP 2,400.00             |
| TOTAL       : PHP 10,800.00            |
+----------------------------------------+
|       Room 202 is now Reserved.        |
|               Thank you!               |
+----------------------------------------+

(menu shown again)
Enter option: 3
+----------------------------------------+
|             RESERVED ROOMS             |
+----------------------------------------+
Room  Type             Cap       Rate   Status
104   Standard Family  4      1800.00   Reserved (Carlito's Andaya)
202   Deluxe Twin      3      2800.00   Reserved (Leo)
207   Executive Suite  5      5200.00   Reserved (Mr. Diddy)
Enter room number to check out (0 to cancel): 104
Confirm check out of room 104? (Y/N): y
Room 104 is now Vacant.
```

## OOP Concepts Used

| Concept | Where |
| --- | --- |
| Classes and constructors | `Room`, `StandardRoom` and `DeluxeRoom` constructors, e.g. `new StandardRoom(101, "Standard Single", 1, 800)` in `ReservationApp` |
| Encapsulation | Private fields in `Room`; status changes only through `reserve()` and `checkOut()` |
| Inheritance and abstraction | Abstract `Room` is the parent of `StandardRoom` and `DeluxeRoom`; abstract method `computeCost(nights, guests)` |
| Polymorphism | `Room[] rooms` with loops that call `displayInfo()` and `computeCost()` on each room type |
| Interfaces | `Reservable` with `reserve()` and `checkOut()`, implemented by `Room` and used as `Reservable reservable = room;` |
| Program logic | Arrays, methods, if/else, while and for loops, and input checks in `ReservationApp` |

## Class Diagram

```mermaid
classDiagram
    class Reservable {
        <<interface>>
        +reserve(String guestName)
        +checkOut()
    }
    class Room {
        <<abstract>>
        -int roomNumber
        -String roomType
        -int capacity
        -double ratePerNight
        -String status
        -String guestName
        +isReserved() boolean
        +displayInfo()
        +computeCost(int nights, int guests)* double
    }
    class StandardRoom {
        +computeCost(int nights, int guests) double
    }
    class DeluxeRoom {
        +computeCost(int nights, int guests) double
    }
    class ReservationApp {
        +main(String[] args)
    }
    Reservable <|.. Room
    Room <|-- StandardRoom
    Room <|-- DeluxeRoom
    ReservationApp ..> Room
    ReservationApp ..> Reservable
```

## Files

| File | Purpose |
| --- | --- |
| `contracts/Reservable.java` | Interface with `reserve()` and `checkOut()` |
| `rooms/Room.java` | Abstract parent class with private fields |
| `rooms/StandardRoom.java` | Subclass: cost with extra bed fee |
| `rooms/DeluxeRoom.java` | Subclass: cost with breakfast and extra bed fee |
| `app/ReservationApp.java` | Main class: sample rooms, menu, reserve and check-out flow, input checks |

## Member Contributions

| Member | Files / methods |
| --- | --- |
| Demecillo, Drake | `rooms/Room.java`, `rooms/StandardRoom.java`, `rooms/DeluxeRoom.java` |
| Rosal, Rudee | `contracts/Reservable.java`, `ReservationApp.java` (menu, reserve and check-out, input checks) |

## Submission

- Repository URL: https://github.com/dierless/dierhotel
- Final commit link:
- Deadline: December 10, 2026, 8:00 PM (Philippine time)