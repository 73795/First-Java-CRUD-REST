# First-Java-CRUD-REST

Student ID: **73795**

A Spring Boot application which is manages customers and it has a Vaadin web interface and a REST API and both use the same data (the same `CustomerRepository`).

## How to run

1. Open the project in IntelliJ IDEA (Java 21).
2. Run `DemoApplication`,   the green arrow next to `main`
3. Wait for `Started DemoApplication` in the console
4. Open the web interface: http://localhost:8080
5. The REST API is available at http://localhost:8080/api

You also can run it from the terminal: `./mvnw spring-boot:run` (on Windows: `mvnw.cmd spring-boot:run`)

Application is using in-memory database. At startup its creating 5 sample customers and data is resetting at every restart

## API endpoints

| Method | Endpoint | Description | Status codes |
|--------|----------|-------------|--------------|
| GET | `/api/customers` | Get all customers | 200 |
| GET | `/api/customers?name=John` | Filter customers by first or last name | 200 |
| GET | `/api/customers/{id}` | Get a customer by ID | 200, 404 |
| POST | `/api/customers` | Create a customer | 201, 400 |
| PUT | `/api/customers/{id}` | Update a customer | 200, 400, 404 |
| DELETE | `/api/customers/{id}` | Delete a customer | 204, 404 |
| GET | `/api/info` | Application information | 200 |
| GET | `/api/customers/statistics` | Number of customers (added by my partner) | 200 |

## Example requests

All example requests also are in [doc/requests.http](doc/requests.http)

Create a customer:

```http
POST http://localhost:8080/api/customers
Content-Type: application/json

{
  "firstName": "John",
  "lastName": "Doe",
  "email": "john@example.com"
}
```

Update a customer:

```http
PUT http://localhost:8080/api/customers/1
Content-Type: application/json

{
  "firstName": "Jane",
  "lastName": "Doe",
  "email": "jane@example.com"
}
```

Other requests:

```http
GET http://localhost:8080/api/customers
GET http://localhost:8080/api/customers?name=bauer
GET http://localhost:8080/api/customers/2
DELETE http://localhost:8080/api/customers/3
GET http://localhost:8080/api/info
GET http://localhost:8080/api/customers/statistics
```

Example response of `GET /api/info`:

```json
{
  "applicationName": "Java CRUD App",
  "version": "1.0.0",
  "studentId": "73795"
}
```

Customers have fields `id`, `firstName`, `lastName` and `email`


## Team collaboration (Pull Requests)

- Partner's Pull Request in my repository (statistics endpoint): https://github.com/73795/First-Java-CRUD-REST/pull/1

- My Pull Request in my partner's repository: https://github.com/alinkamalinka73686/First-Java-CRUD-REST/pull/1
