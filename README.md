# Hotel Management System

## Description

Hotel Management System is a Java console application designed for internal use by hotel receptionists and administrators. The system allows staff to manage guests, rooms, reservations, and payments efficiently.

The project was developed following Object-Oriented Programming principles, including:

* Abstraction
* Encapsulation
* Inheritance
* Polymorphism

The application stores information using Java object serialization, allowing data persistence between executions.

---

## Main Features

### Guest Management

* Register guests
* Search guests by ID
* Search guests by full or partial name
* Update guest information
* Delete guests
* List all guests

### Room Management

* Register rooms
* Search rooms
* Update room information
* Delete rooms
* List all rooms
* Check room availability

### Reservation Management

* Create reservations
* List reservations
* Cancel reservations

### Payment Management

* Register payments
* List payments

### Reports

* Occupancy report
* Availability report

### Artificial Intelligence Component

The system includes a recommendation engine that suggests available rooms based on hotel data.

### Persistence

All information is stored using:

* ObjectOutputStream
* ObjectInputStream

Data is saved in a serialized file and can be loaded in future executions.

---

## Technologies Used

* Java 17
* Visual Studio Code
* Object Serialization
* ArrayList Collections

---

## Project Structure

src/

├── ui/

│ ├── Main.java

│ ├── Menu.java

│ └── Console.java

├── domain/

│ ├── Hotel.java

│ ├── Room.java

│ ├── Guest.java

│ ├── Employee.java

│ ├── Person.java

│ ├── Reservation.java

│ ├── Payment.java

│ └── RecommendationEngine.java

└── data/

├── DataManager.java

└── FileConstants.java

---

## UML Class Diagram

I have it drawn in a notebook, and I don't know how to upload it to GitHub as a photo.


---

## Authors

Kevin Alexis López Gaviria

University of Caldas

Object-Oriented Programming Project
