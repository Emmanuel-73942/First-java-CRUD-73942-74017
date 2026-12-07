# Contact Manager

A small Java CRUD web application for practising Spring Boot, Git, and collaboration. You can create, view, edit, and delete contacts with a name, email address, and optional phone number.

## Requirements

- Java 17 or newer
- Maven 3.6.3 or newer

## Run locally

From the project directory, start the application:

```shell
mvn spring-boot:run
```

Open [http://localhost:8080](http://localhost:8080) in your browser. The contact list is the home page.

To run the tests:

```shell
mvn test
```

## Project structure

- `ContactManagerApplication` starts Spring Boot.
- `contact/Contact` is the contact entity and its validation rules.
- `contact/ContactRepository` uses Spring Data JPA to save and find contacts.
- `contact/ContactController` connects browser requests to the repository.
- `templates/contacts` contains the Thymeleaf pages.
- `application.properties` configures the in-memory H2 database.

The database is in memory, so contacts are cleared when the application stops. This keeps local setup simple and requires no separate database installation.
