# Equipment Management (Chapter 6: Spring Boot)

The Chapter 5 layered application moved to Spring Boot 4.2.0 (Java 21).
Spring now creates the objects and injects their dependencies; the manual
wiring of `Main.java` is gone. The starting point is tagged `before-spring-boot`.

## Packages

| Package | Content |
|---------|---------|
| `model` | Equipment, GenericEquipment, Laptop, Projector, Category, Status |
| `repository` | `EquipmentRepository`, `InMemoryEquipmentRepository` (`@Repository`) |
| `service` | `EquipmentService` (`@Service`, all business rules) |
| `controller` | `EquipmentWebController` (`@RestController`), `EquipmentPageController` (`@Controller`) |
| `config` | `SampleDataLoader` fills 3 sample items at startup |
| `ioc` | Small IoC demo: manual version and Spring version of the same example |

## Run

```
mvn spring-boot:run
mvn test
```

Spring Security is on the classpath, so every URL asks for a login first.
Development credentials (in `application.properties`): user `admin`,
password `admin123`. Replace them in the security chapter.

## Endpoints (GET)

| URL | Result |
|-----|--------|
| `/hello` | Hello, Spring Boot! |
| `/equipment` | One line per equipment |
| `/equipment?name=dell` | Equipment whose name contains "dell" |
| `/equipment/1001` | Details of equipment 1001 |
| `/equipment/9999` | HTTP 404 with a message |
| `/search?name=epson` | Search with `@RequestParam` |
| `/equipment-page` | HTML page rendered by Thymeleaf |

## Git workflow

Each part was developed on a feature branch (`feature/ioc-demo`,
`feature/spring-annotations`, `feature/web-controller`) and merged into `main`.
