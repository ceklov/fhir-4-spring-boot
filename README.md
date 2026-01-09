# FHIR R4 REST API with Spring Boot

This project provides a FHIR-compliant REST API using Spring Boot that implements a minimal, correct subset of FHIR R4.

## Scope

### FHIR Version

- [HL7 FHIR R4 (4.0.x)](https://hl7.org/fhir/R4/index.html)

### Resources

- Encounter
- Observation
- Organization
- Patient
- Practitioner

### FHIR REST Interactions

- `GET /{resource}/{id}` (read)
- `GET /{resource}` (search)
- `POST /{resource}` (create)
- `PUT /{resource}/{id}` (update)
- `DELETE /{resource}/{id}` (delete)

### Search Parameters

- **Encounter**: `subject`, `date`
- **Observation**: `code`, `subject`, `date`
- **Organization**: `name`
- **Patient**: `name`, `family`, `given`, `identifier`
- **Practitioner**: `name`

## Architecture

- Spring Boot layered architecture (controller / service / repository)
- [HAPI FHIR](https://hapifhir.io/) for models and validation
- In-memory H2 database for persistence

## How to Run Locally

1. **Prerequisites**:
   - Java 11
   - Maven 3.6+

2. **Build the application**:
   ```bash
   mvn clean install
   ```

3. **Run the application**:
   ```bash
   java -jar fhir-api-web/target/fhir-api-web-1.0.0.jar
   ```

   The application will be available at `http://localhost:8080`.

## FHIR Compliance

FHIR compliance is enforced through the use of the HAPI FHIR library. Incoming resources are validated against the FHIR R4 specification using the `FhirValidator`. If a resource is not compliant, the API will return an `OperationOutcome` with a detailed error message.

## Example Requests/Responses

### Patient

- **Create**:
  ```bash
  curl -X POST -H "Content-Type: application/json" -d @examples/patient.json http://localhost:8080/fhir/Patient
  ```

- **Read**:
  ```bash
  curl http://localhost:8080/fhir/Patient/1
  ```

### Encounter

- **Create**:
  ```bash
  curl -X POST -H "Content-Type: application/json" -d @examples/encounter.json http://localhost:8080/fhir/Encounter
  ```

- **Read**:
  ```bash
  curl http://localhost:8080/fhir/Encounter/1
  ```

### Observation

- **Create**:
  ```bash
  curl -X POST -H "Content-Type: application/json" -d @examples/observation.json http://localhost:8080/fhir/Observation
  ```

- **Read**:
  ```bash
  curl http://localhost:8080/fhir/Observation/1
  ```

### Organization

- **Create**:
  ```bash
  curl -X POST -H "Content-Type: application/json" -d @examples/organization.json http://localhost:8080/fhir/Organization
  ```

- **Read**:
  ```bash
  curl http://localhost:8080/fhir/Organization/1
  ```

### Practitioner

- **Create**:
  ```bash
  curl -X POST -H "Content-Type: application/json" -d @examples/practitioner.json http://localhost:8080/fhir/Practitioner
  ```

- **Read**:
  ```bash
  curl http://localhost:8080/fhir/Practitioner/1
  ```
