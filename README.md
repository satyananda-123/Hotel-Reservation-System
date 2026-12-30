<div align="center">

# 🏨 Hotel Reservation System

**A console-based Java OOP application for browsing rooms, booking stays with payment confirmation, cancelling reservations, and persisting records to disk.**

![Java](https://img.shields.io/badge/Java-Console_App-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![OOP](https://img.shields.io/badge/Architecture-OOP-4B8BBE?style=for-the-badge)
![Storage](https://img.shields.io/badge/Persistence-File_I%2FO-2EA44F?style=for-the-badge)

[Features](#-key-features) • [Room Inventory](#-available-room-categories) • [Menu & Usage](#-menu--usage) • [Getting Started](#-getting-started) • [Code Design](#-code-design)

</div>

---

## 📖 Overview

The **Hotel Reservation System** is a lightweight, menu-driven **Java** application demonstrating core **Object-Oriented Programming (OOP)** principles and **Java File I/O**. Guests or staff can inspect available rooms, reserve a room after confirming payment, cancel active bookings, and view saved reservation logs stored in `bookings.txt`.

---

## ✨ Key Features

- 🛏️ **Live Room Availability** — Lists all currently unbooked rooms with room number, category, and nightly price (in ₹).
- 📅 **Room Booking with Payment Confirmation** — Captures customer name, displays the amount due, and requires explicit `yes`/`no` confirmation before completing a reservation.
- ❌ **Booking Cancellation** — Frees the room immediately and removes the matching reservation record from `bookings.txt` safely using a temporary file swap.
- 📄 **Persistent Booking Log** — Automatically appends confirmed bookings to `bookings.txt` and displays all recorded entries on demand.
- 🧱 **Clean OOP Structure** — Separates responsibilities into `Room`, `Booking`, `Hotel`, and `HotelReservationSystem` classes.

---

## 🛏️ Available Room Categories

| Room No. | Category | Price (₹) |
| :---: | :---: | :---: |
| `101` | Standard | ₹2,000 |
| `102` | Standard | ₹2,000 |
| `201` | Deluxe | ₹3,500 |
| `202` | Deluxe | ₹3,500 |
| `301` | Suite | ₹6,000 |

---

## 🏗️ Code Design

```mermaid
classDiagram
    class Room {
        +int roomNumber
        +String category
        +double price
        +boolean isBooked
    }
    class Booking {
        +String customerName
        +int roomNumber
        +String category
        +double amountPaid
    }
    class Hotel {
        +ArrayList~Room~ rooms
        +ArrayList~Booking~ bookings
        +showAvailableRooms()
        +bookRoom(Scanner)
        +cancelBooking(Scanner)
        +viewBookings()
        +saveBookingToFile(...)
        +removeBookingFromFile(int)
    }
    Hotel "1" *-- "*" Room : manages
    Hotel "1" *-- "*" Booking : tracks
```

---

## 🖥️ Menu & Usage

When running the program, you are greeted with an interactive loop:

```text
===== HOTEL RESERVATION SYSTEM =====
1. View Available Rooms
2. Book Room
3. Cancel Booking
4. View Booking Details
0. Exit
Enter choice:
```

### Sample Record in `bookings.txt`

```text
Customer: Aarav Sharma, Room: 201, Category: Deluxe, Paid: ₹3500.0
```

---

## 🚀 Getting Started

### Prerequisites

- **JDK 8** or higher installed and added to `PATH`

### Compile & Run

```bash
git clone https://github.com/satyananda-123/Hotel-Reservation-System.git
cd Hotel-Reservation-System
javac HotelReservationSystem.java
java HotelReservationSystem
```

---

## 📁 Project Structure

```text
Hotel-Reservation-System/
├── HotelReservationSystem.java   # Room, Booking, Hotel & main CLI application
└── README.md                     # Project documentation
```

*(A `bookings.txt` file is generated automatically in the working directory when the first room is booked.)*

---

## 💡 Ideas for Future Enhancement

- Load previously booked rooms from `bookings.txt` at startup so in-memory room status stays synced across restarts.
- Add check-in/check-out dates and multi-night billing calculations.
- Add input validation to handle non-numeric menu input gracefully.

---

## 👨‍💻 Author

**Satyananda Sahoo** — [@satyananda-123](https://github.com/satyananda-123)

<div align="center">

⭐ *If you like this Java project, feel free to leave a star!*

</div>
