# Equipment MVC (Chapter 5)

The Chapter 4 JavaFX application refactored from "logic inside event handlers"
to MVC and a layered architecture. The starting point is tagged
`before-mvc-refactoring`.

![MVC diagram](docs/mvc-diagram.png)

## Layers

| Layer | Classes | Responsibility |
|-------|---------|----------------|
| View | `gui.javafx.EquipmentFxView`, `equipment-view.fxml`, `equipment.css` | Displays data, reads input, live search, forwards events |
| View contract | `gui.javafx.EquipmentView` | Interface the controller uses to talk to any view |
| Controller | `gui.javafx.EquipmentController` | Calls the service, tells the view what to show |
| Service | `service.EquipmentService` | All business rules |
| Repository | `repository.EquipmentRepository`, `InMemoryEquipmentRepository` | Storage |
| Model | `model.*` | Equipment, Category, Status |
| Wiring | `gui.javafx.Main` | Creates the objects by hand (constructor injection) |

## Business rules (in the service only)

1. Equipment name is mandatory.
2. Names are unique, ignoring letter case and surrounding spaces.
3. Category and status are mandatory.
4. Equipment must exist before deletion.
5. Loaned equipment cannot be deleted.
6. New equipment receives a unique id (highest existing id + 1).

## Commands

| Action | Command |
|--------|---------|
| Run the tests | `mvn test` |
| Run the application | `mvn javafx:run` |

## Tests

The service is tested with `FakeEquipmentRepository` and the controller with a
fake view, so no window is needed. The sample data loaded by `Main` contains a
loaned projector (1002), which is useful to see rule 5 in the interface.
