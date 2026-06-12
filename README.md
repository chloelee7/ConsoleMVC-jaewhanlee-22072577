# ConsoleMVC-jaewhanlee-22072577

Console MVC Skeleton PoC for the semiconductor sample assignment.

## Goal

This project proves that a Java 17 console application can separate Model, View, and Controller responsibilities while supporting a simple Sample registration and listing flow.

## Package Responsibilities

- `model`: domain data. `Sample` represents one semiconductor sample.
- `view`: console input/output boundary. Views read menu/sample input and render messages or lists.
- `controller`: application flow. The controller reads commands from the view and calls the service.
- `service`: use-case logic for registering and listing samples.
- `repository`: data access boundary. This PoC uses an in-memory repository only.
- `app`: application bootstrap and dependency wiring.

## Run

```bash
./gradlew run
```

Menu:

- `1`: register a sample.
- `2`: list registered samples.
- `0`: exit.

## Test

```bash
./gradlew test
```

The controller test uses a fake view, so the MVC flow is tested without interactive console input.
