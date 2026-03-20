# Anime Character API

Production-ready Spring Boot backend for an Anime Database.

## Tech Stack

- Java 17
- Spring Boot 3.4.3
- Spring Web
- Spring Data JPA
- PostgreSQL (runtime)
- H2 (test profile)
- Lombok
- Maven

## Project Structure

```text
anime-character-api/
  pom.xml
  README.md
  src/
    main/
      java/com/example/animecharacterapi/
        AnimeCharacterApiApplication.java
        controller/
          AnimeController.java
          CategoryController.java
          CharacterController.java
        domain/
          Anime.java
          Category.java
          Character.java
          CharacterStatus.java
        dto/
          AnimeRequest.java
          AnimeResponse.java
          CategoryRequest.java
          CategoryResponse.java
          CharacterRequest.java
          CharacterResponse.java
        exception/
          ApiErrorResponse.java
          GlobalExceptionHandler.java
          ResourceNotFoundException.java
        repository/
          AnimeRepository.java
          CategoryRepository.java
          CharacterRepository.java
        service/
          AnimeService.java
          CategoryService.java
          CharacterService.java
          impl/
            AnimeServiceImpl.java
            CategoryServiceImpl.java
            CharacterServiceImpl.java
      resources/
        application.yml
    test/
      java/com/example/animecharacterapi/
        AnimeCharacterApiApplicationTests.java
```

## Domain Model

- One Anime -> Many Categories
- One Category -> Many Characters
- Character `status` uses enum: `ALIVE`, `DEAD`, `UNKNOWN`
- Character `tags` stored with `@ElementCollection`

## Endpoints

### Anime

- `POST /api/anime`
- `GET /api/anime`
- `GET /api/anime/{id}`

### Category

- `POST /api/categories`
- `GET /api/categories/by-anime/{animeId}`

### Character

- `POST /api/characters`
- `GET /api/characters`
- `GET /api/characters/by-category/{categoryId}`
- `GET /api/characters/search?name=`
- `GET /api/characters/filter?status=`

## Sample JSON for POST Requests

### Create Anime

```json
{
  "name": "Attack on Titan"
}
```

### Create Category

```json
{
  "name": "Scouts",
  "animeId": 1
}
```

### Create Character

```json
{
  "name": "Levi Ackerman",
  "role": "Captain",
  "status": "ALIVE",
  "tags": ["strong", "strategist", "fan-favorite"],
  "categoryId": 1
}
```

## Example Postman Requests

Use `Content-Type: application/json` for POST requests.

### 1) Create Anime

- Method: `POST`
- URL: `http://localhost:8080/api/anime`
- Body:

```json
{
  "name": "Naruto"
}
```

### 2) List Anime

- Method: `GET`
- URL: `http://localhost:8080/api/anime`

### 3) Get Anime by ID

- Method: `GET`
- URL: `http://localhost:8080/api/anime/1`

### 4) Create Category

- Method: `POST`
- URL: `http://localhost:8080/api/categories`
- Body:

```json
{
  "name": "Leaf Village Ninjas",
  "animeId": 1
}
```

### 5) Get Categories by Anime

- Method: `GET`
- URL: `http://localhost:8080/api/categories/by-anime/1`

### 6) Create Character

- Method: `POST`
- URL: `http://localhost:8080/api/characters`
- Body:

```json
{
  "name": "Kakashi Hatake",
  "role": "Jonin",
  "status": "ALIVE",
  "tags": ["copy ninja", "sensei", "sharingan"],
  "categoryId": 1
}
```

### 7) List Characters

- Method: `GET`
- URL: `http://localhost:8080/api/characters`

### 8) Get Characters by Category

- Method: `GET`
- URL: `http://localhost:8080/api/characters/by-category/1`

### 9) Search Characters by Name

- Method: `GET`
- URL: `http://localhost:8080/api/characters/search?name=kaka`

### 10) Filter Characters by Status

- Method: `GET`
- URL: `http://localhost:8080/api/characters/filter?status=ALIVE`

## Run Instructions

1. Start PostgreSQL and create DB: `anime_db`
2. Update `spring.datasource.*` in `application.yml` if needed
3. Run application:

```bash
mvn spring-boot:run
```

4. Run tests with H2:

```bash
mvn test
```
