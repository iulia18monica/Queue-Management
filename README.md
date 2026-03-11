# Multithreaded Queue Management System ⏳

This Java application simulates a real-time queue management system where multiple clients are served at different cash registers (queues) operating in parallel. The project focus is on **concurrency**, **thread synchronization**, and **load balancing**.

## 🧠 Logic & Strategy
* **Client Generation:** Each client has a specific arrival time and service duration.
* **Smart Distribution:** Clients are automatically assigned to the queue with the **minimum waiting time** (shortest total service time remaining), ensuring efficient load balancing.
* **Parallel Processing:** Each queue runs on its own dedicated thread, processing clients independently.
* **Analytics:** At the end of the simulation, the system calculates and displays the **Average Waiting Time**.

## 📊 Design & Documentation
The project includes several diagrams created with `draw.io` to visualize the architecture:
* **UML Diagram:** Class structure and relationships.
* **Case Diagram:** User interactions and system flow.
* **Package Diagram:** Project modularity.

## 🛠️ Tech Stack
* **Language:** Java (JDK 17+)
* **Build Tool:** Maven
* **Concurrency:** `Thread`, `Runnable`, `BlockingQueue`
* **IDE:** IntelliJ IDEA
