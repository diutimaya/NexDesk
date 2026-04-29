# NexDesk — Agent Dashboard & Ticket System

NexDesk is a modern, event-driven Customer Support Ticket System. It features a premium, brutalist-minimal frontend dashboard built with HTML/CSS/JS, and a robust Java Spring Boot backend powered by Apache Kafka and MySQL.

## Features
- **Premium Agent Dashboard**: A responsive, dark-themed UI for support agents to manage their queues.
- **Real-Time Event Streaming**: Automatic Agent assignment and state changes via Kafka.
- **Robust Persistence**: Data is safely stored and managed via MySQL and Hibernate JPA.
- **Dockerized Environment**: The entire stack (Backend App, MySQL, Kafka, Zookeeper) is fully containerized.

## Tech Stack
- **Frontend**: Vanilla HTML, CSS, JavaScript (No frameworks)
- **Backend**: Java 17, Spring Boot, Spring Data JPA
- **Message Broker**: Apache Kafka, Confluent Zookeeper
- **Database**: MySQL 8.0
- **Deployment**: Docker, Docker Compose

## Setup Instructions

Ensure you have **Docker** and **Docker Compose** installed on your system.

1. **Start the Entire Stack:**
   Navigate to the project root directory and run:
   ```bash
   docker-compose up -d
   ```
   This command will build the Java backend image and start the application alongside MySQL, Kafka, and Zookeeper.

2. **Access the Application:**
   - **Agent Dashboard UI**: Open `http://localhost:8081/` in your browser.
   - **Backend API**: The REST API is available at `http://localhost:8081/`.

## Testing the API

You can also use tools like Postman or `curl` to interact directly with the event-driven API.

### 1. Create an Agent (Required for assignment)
```bash
curl -X POST http://localhost:8081/agents \
     -H "Content-Type: application/json" \
     -d '{"name": "Jane Doe", "email": "jane@nexdesk.com", "isAvailable": true}'
```

### 2. Create a Ticket
```bash
curl -X POST http://localhost:8081/tickets \
     -H "Content-Type: application/json" \
     -d '{"title": "Login Issue", "description": "User cannot login", "priority": "HIGH"}'
```

### 3. Get All Tickets
```bash
curl http://localhost:8081/tickets
```

### 4. Update Ticket Status
```bash
curl -X PUT "http://localhost:8081/tickets/1/status?status=RESOLVED"
```

## UI Interactions
The NexDesk UI is fully interactive:
- Use the sidebar to filter the dashboard views instantly.
- Create new tickets directly from the "+ NEW TICKET" slide-out panel (which triggers Kafka events in the background).
- Resolve tickets with one click to watch the stat counters bump and Kafka events flow.
- Toggle between Light and Dark mode using the sun/moon icon in the top right.
