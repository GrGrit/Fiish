# 🐟 Fishing E-Store

A full-stack e-commerce platform for fishing supplies — built with **Spring Boot**, **Vue.js**, and **PostgreSQL**, fully containerized using **Docker Compose**.  
The backend manages products, orders, and user data, while the frontend provides a clean, modern shopping interface.

---

## ⚙️ Tech Stack

**Backend**
- Java 21
- Spring Boot 3.x (Gradle)
- Liquibase (for database schema migrations)

**Frontend**
- Vue.js 3
- Node.js / Vite

**Database**
- PostgreSQL 14.1 (Dockerized)

**Containerization**
- Docker & Docker Compose

---

## 📁 Project Structure

```
.
├── backend/            # Spring Boot application
│   ├── src/            # Java source code
│   ├── build.gradle    # Gradle build file
│   └── ...             
│
├── frontend/           # Vue.js frontend
│   ├── src/
│   ├── package.json
│   └── ...
│
├── docker-compose.yml  # Docker Compose setup for Postgres
└── README.md
```

---

## 🐳 Running with Docker Compose

The project uses Docker Compose to set up the PostgreSQL database.  
You can extend this file later to include backend and frontend containers as well.

### 1️⃣ Start the database

```bash
docker-compose up -d
```

**`docker-compose.yml` example**
```yaml
version: "3.9"
services:
  postgres:
    image: postgres:14.1
    container_name: fishing_postgres
    environment:
      - POSTGRES_USER=postgres
      - POSTGRES_PASSWORD=kalamees
      - POSTGRES_DB=fishing_store
    ports:
      - "5432:5432"
    volumes:
      - ./postgres-data:/var/lib/postgresql/data
```

> 🗃️ The data will persist in the `postgres-data/` folder on your host machine.

---

## 🧩 Backend Setup (Spring Boot)

### 1️⃣ Navigate to the backend directory
```bash
cd backend
```

### 2️⃣ Configure environment variables

Create a `.env` or use your IDE’s run configuration:

```env
SPRING_DATASOURCE_URL=jdbc:postgresql://localhost:5432/fishing_store
SPRING_DATASOURCE_USERNAME=postgres
SPRING_DATASOURCE_PASSWORD=kalamees
SPRING_JPA_HIBERNATE_DDL_AUTO=none
SPRING_LIQUIBASE_CHANGE_LOG=classpath:db/changelog/db.changelog-master.yaml
```

### 3️⃣ Run the backend
```bash
./gradlew bootRun
```

The backend will start on [http://localhost:8080](http://localhost:8080)

---

## 🧱 Database Migrations (Liquibase)

Liquibase manages schema updates automatically on application startup.

Main changelog file:
```
backend/src/main/resources/db/changelog/db.changelog-master.yaml
```

To apply migrations manually:
```bash
./gradlew update
```

---

## 💻 Frontend Setup (Vue.js)
Before starting the frontend, make sure the **Spring Boot backend** is already running
(on [http://localhost:8080](http://localhost:8080)).

### 1️⃣ Navigate to the frontend directory
```bash
cd frontend
```

### 2️⃣ Install dependencies
```bash
npm install
```

### 3️⃣ Run the development server
```bash
npm run dev
```

The frontend will be available on [http://localhost:5173](http://localhost:5173)

---

## 🔗 Connecting Frontend and Backend

In your frontend `.env` (or equivalent config), make sure to point API requests to the backend:

```env
VITE_API_BASE_URL=http://localhost:8080/api
```

---

## 🧰 Useful Commands

| Action | Command |
|--------|----------|
| Start Postgres | `docker-compose up -d` |
| Stop containers | `docker-compose down` |
| Run backend | `./gradlew bootRun` |
| Run frontend | `npm run dev` |
| Run Liquibase manually | `./gradlew update` |

---

## 🧑‍💻 Author

**Fishing E-Store Team**  
- Markus Käpp
- Sander Roosimäe
- Gregor Gritsenko

Developed with ❤️ using Java, Spring Boot, Vue, and PostgreSQL.

---

## 📄 License

This project is licensed under the [MIT License](LICENSE).

