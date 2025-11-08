# Avitech – Command Processor (Producer–Consumer)

## 📋 Assignment Description

The goal of this project is to implement a **command-processing system** in pure **Java** using the **Producer–Consumer
pattern**.  
Commands are produced by the main thread and consumed by a background thread that processes them in **FIFO order**.

This project demonstrates:

- Java and JDK know-how
- OOP design and clean code practices
- Concurrent programming and synchronization
- Logging and exception handling
- Unit testing experience
- Pure JDK implementation (no frameworks)

---

## 🧱 Supported Commands

| Command       | Description                            |
|---------------|----------------------------------------|
| **Add**       | Adds a user into an in-memory database |
| **PrintAll**  | Prints all users to standard output    |
| **DeleteAll** | Deletes all users from the database    |

### User Model

The database table `SUSERS` is represented by an in-memory collection with the following columns:
USER_ID, USER_GUID, USER_NAME


---

## ▶️ Demonstration (Main Sequence)

The `Main` class executes the following sequence of commands:

```java
Add (1, "a1", "Robert")
Add (2, "a2", "Martin")
PrintAll
DeleteAll
PrintAll

Expected Output:

SUSERS content:
  User{userId=1, userGuid='a1', userName='Robert'}
  User{userId=2, userGuid='a2', userName='Martin'}
No users in SUSERS.


