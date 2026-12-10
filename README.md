# Diershade Manor - Room Reservation System

## Members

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

```
javac app/*.java contracts/*.java rooms/*.java
java app.ReservationApp
```

## Sample Run

```
+----------------------------------------+
|          WELCOME, DEAR GUEST           |
|           TO DIERSHADE MANOR           |
| We are delighted to have you with us.  |
+----------------------------------------+

+----------------------------------------+
|            DIERSHADE MANOR             |
+----------------------------------------+
| [1] Explore rooms                      |
| [2] Reserve a room                     |
| [3] Check out                          |
| [0] Leave                              |
+----------------------------------------+
Select an option: 2
+----------------------------------------+
|               ROOM LIST                |
+----------------------------------------+
Room  Type             Cap       Rate   Status
101   Standard Single  1       800.00   Vacant
102   Standard Double  2      1200.00   Vacant
103   Standard Twin    2      1300.00   Vacant
104   Standard Family  4      1800.00   Reserved (Carlito's Andaya)
105   Standard Double  2      1200.00   Vacant
106   Standard Twin    2      1300.00   Vacant
201   Deluxe King      2      2500.00   Vacant
202   Deluxe Twin      3      2800.00   Vacant
203   Deluxe Family    4      3500.00   Vacant
204   Deluxe Suite     4      4200.00   Vacant
205   Deluxe King      2      2500.00   Vacant
206   Executive Suite  5      5200.00   Reserved (Mr. Diddy)
207   Executive Suite  5      5200.00   Vacant
Choose your desired room (0 to return): 204
Name of honored guest: Dier
Number of accompanying guests: 3
Duration of stay: 5

+----------------------------------------+
|          CONFIRM RESERVATION           |
+----------------------------------------+
| Room number : 204 (Deluxe Suite)       |
| Guest name  : Dier                     |
| Nights      : 5                        |
| Guests      : 3                        |
| Total       : PHP 25,000.00            |
+----------------------------------------+
Confirm reservation? (Y/N): y

+----------------------------------------+
|          RESERVATION RECEIPT           |
+----------------------------------------+
| Room        : 204 (Deluxe Suite)       |
| Guest       : Dier (3 guest/s)         |
| Room cost   : PHP 21,000.00            |
| Extras      : PHP 4,000.00             |
| TOTAL       : PHP 25,000.00            |
+----------------------------------------+
|       Room 204 is now Reserved.        |
|   We await your arrival, dear guest.   |
+----------------------------------------+

(menu shown again)
Select an option: 3
+----------------------------------------+
|             RESERVED ROOMS             |
+----------------------------------------+
Room  Type             Cap       Rate   Status
104   Standard Family  4      1800.00   Reserved (Carlito's Andaya)
204   Deluxe Suite     4      4200.00   Reserved (Dier)
206   Executive Suite  5      5200.00   Reserved (Mr. Diddy)
Select the room to be vacated (0 to return): 206
Confirm check out of room 206? (Y/N): y
Room 206 is now Vacant.
Thank you for gracing our manor with your presence.

(menu shown again)
Select an option: 0
THE MANOR BIDS YOU FAREWELL
Until we meet again, dear guest.
```

## OOP Concepts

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

## Contributions

| Member | Files / methods |
| --- | --- |
| Demecillo, Drake | `rooms/Room.java`, `rooms/StandardRoom.java`, `rooms/DeluxeRoom.java`, `README.md` |
| Rosal, Rudee | `contracts/Reservable.java`, `ReservationApp.java` (menu, reserve and check-out, input checks) |

## Submission

- Repository URL: https://github.com/dierless/Diershade-Manor
- Final commit link: https://github.com/dierless/Diershade-Manor/commit/075fd6f489cfcfb0b800409b1747873f7d63ff21
- Deadline: December 10, 2026, 8:00 PM (Philippine time)