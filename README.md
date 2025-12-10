# 🏨 Hotel Reservation System (Java)

![Java](https://img.shields.io/badge/Java-17-blue)
![Status](https://img.shields.io/badge/Status-Completed-brightgreen)
![Platform](https://img.shields.io/badge/Platform-Console-orange)
![Type](https://img.shields.io/badge/Type-Mini%20Project-blueviolet)

A complete **Hotel Reservation System** built using **Core Java, OOP, Collections, and File Handling**.  
This system manages rooms, guests, bookings, check-in/check-out, and pricing with full data persistence.

---

## 🚀 Features

### 🛏 Room Management

- Add Room
- View Rooms
- Track availability
- Price per night

### 👤 Guest Management

- Add Guest
- View Guests
- Auto-generate Guest IDs

### 📅 Booking System

- Book Rooms
- Check room availability
- Store number of nights
- Auto-calculate total charges
- Generate Booking IDs

### 🚪 Check-in / Check-out

- Mark booking as CHECKED_IN
- Mark booking as CHECKED_OUT
- Auto-release room on checkout

### 💾 File Persistence

Data stored in:

- `rooms.txt`
- `guests.txt`
- `bookings.txt`

Files auto-created if missing.

---

## 🧱 Project Structure

HotelReservationSystem/
├── src/
│ ├── Room.java
│ ├── Guest.java
│ ├── Booking.java
│ ├── HotelService.java
│ └── Main.java
│
├── rooms.txt
├── guests.txt
├── bookings.txt
├── README.md
└── .gitignore

---

## ▶️ How to Run the Project

### **1️⃣ Open Terminal**

cd HotelReservationSystem

### **2️⃣ Create bin folder**

mkdir bin

### **3️⃣ Compile Java files**

javac -d bin src/\*.java

### **4️⃣ Run the application**

java -cp bin Main

---

## 🧪 Sample Menu

=== Hotel Reservation System ===

Add Room

View Rooms

Add Guest

View Guests

Book Room

View Bookings

Check-in

Check-out

Exit

---

## 🔮 Future Enhancements

- Cancel booking
- Detailed invoice generation
- Multi-room booking
- Room type filtering
- Search guest by name
- Guest history view
- GUI version (Swing / JavaFX)
- MySQL + JDBC upgrade

---

## ✨ Author

**Devansh Kumar**  
Java Developer | MERN Stack | Spring Boot
