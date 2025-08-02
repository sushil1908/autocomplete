# Autocomplete Engine

A Spring Boot project implementing a real-time autocomplete engine with ranking by frequency and recency, using Trie, Min-Heap, and MRU cache.

## Features
- Fast prefix search with Trie
- Top-K suggestions ranked by frequency and recency
- REST API endpoints for autocomplete and word updates
- In-memory MRU cache for recency
- Easily extendable for persistence or personalization

## Getting Started

### Build
```sh
mvn clean install
```

### Run
```sh
mvn spring-boot:run
```

### API Endpoints

#### Add/Update a Word
- **POST** `/api/autocomplete`
- **Body:**
  ```json
  { "word": "hello" }
  ```
- **Response:**
  ```json
  "Word updated: hello"
  ```

#### Get Autocomplete Suggestions
- **GET** `/api/autocomplete?prefix=he&k=5`
- **Response:**
  ```json
  ["hello", "help", "helium"]
  ```

### API Documentation
- Swagger UI available at: [http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)

## Project Structure
- `controller/` — REST controllers
- `service/` — Business logic
- `trie/` — Trie data structure
- `ranking/` — Top-K heap
- `cache/` — MRU cache
- `dto/` — Request/response models
- `config/` — Configuration classes

## Notes
- All data is in-memory (no persistence by default).
- Extend as needed for database or file storage.

---
