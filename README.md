# Gestor de Tareas

Aplicación de consola para la gestión de listas de tareas por proyectos, evolucionada desde el
kata original `TaskList` (Java + Maven) para eliminar la **obsesión por los tipos primitivos** y
modelar explícitamente el dominio del negocio.

## Cómo ejecutar

```bash
mvn test                              # suite de pruebas
mvn package appassembler:assemble     # empaquetado
sh target/appassembler/bin/task-list  # aplicación
# o simplemente: ./run
```

## Comandos

| Comando | Descripción |
|---|---|
| `view by project` | Muestra las tareas agrupadas por proyecto (incluye proyectos vacíos). Sustituye al antiguo `show`. |
| `view by date` | Muestra las tareas agrupadas por fecha de creación, en orden cronológico. |
| `view by deadline` | Muestra las tareas agrupadas por fecha límite; las que no tienen fecha se agrupan al final como `No deadline`. |
| `add project <nombre>` | Crea un proyecto (si ya existe, lo reinicia, conservando el comportamiento original). |
| `add task <proyecto> <ID> <descripción>` | Añade una tarea con un ID alfanumérico definido por el usuario. |
| `check <ID>` / `uncheck <ID>` | Marca o desmarca una tarea como realizada. |
| `deadline <ID> <fecha>` | Asigna una fecha límite opcional en formato `yyyy-MM-dd`. |
| `today` | Muestra las tareas pendientes cuya fecha límite es el día actual. |
| `delete <ID>` | Elimina permanentemente la tarea indicada. |
| `help` | Muestra la ayuda. |
| `quit` | Sale de la aplicación. |

Reglas de los identificadores: solo caracteres alfanuméricos (`[A-Za-z0-9]+`), sin espacios ni
caracteres especiales, y únicos en toda la aplicación.

## Arquitectura y capas

El código se organiza en tres capas con dependencias unidireccionales:

- **`domain`** — el modelo del negocio. No conoce consola, ficheros ni base de datos.
- **`application`** — casos de uso (comandos y consultas) que orquestan el dominio. Devuelve DTOs
  de solo lectura hacia la infraestructura.
- **`infrastructure`** — adaptadores técnicos: consola (`CommandDispatcher`), generación de
  identificadores y persistencia en memoria (`InMemoryTaskRepository`).

```
domain  <--  application  <--  infrastructure
```

La capa de dominio depende de la abstracción `TaskRepository` (puerto propio del negocio); la
implementación concreta vive en `infrastructure.persistence`, aplicando **inversión de
dependencias**. La consola es la única capa que trabaja con `String` de entrada/salida, fechas en
texto y colecciones técnicas, tal y como permite la excepción de infraestructura del enunciado.

## Modelo de dominio

### Entidades

- **`Task`** — tarea con identidad (`TaskId`), descripción, estado, fecha de creación y fecha
  límite opcional. Su estado se modifica con `markDone()`, `markPending()` y
  `assignDeadline(...)`; no expone setters ni getters de primitivos.
- **`Project`** — proyecto con nombre (`ProjectName`) y una colección de tareas encapsulada en el
  objeto de valor `Tasks`. Es inmutable: `add`/`remove` devuelven un nuevo `Project`.

### Objetos de valor

- **`TaskId`** — valida el formato alfanumérico y garantiza la identidad de la tarea.
- **`TaskDescription`** — encapsula la descripción.
- **`Deadline`** — encapsula la fecha límite, sabe compararse cronológicamente y responder
  `isOn(fecha)`.
- **`CreationDate`** — fecha de creación de la tarea, comparable.
- **`ProjectName`** — nombre de proyecto validado.
- **`Tasks`** — colección de tareas con comportamiento (`add`, `remove`, `find`,
  `sortedByCreation`, `sortedByDeadline`), sin exponer la lista interna.
- **`Projects`** — colección de proyectos con búsqueda y acceso a todas sus tareas.

### Objetos frente a estructuras de datos

Los objetos de dominio (`Task`, `Project`, VOs) contienen comportamiento y ocultan su estado. Para
la comunicación con la infraestructura se usan **DTOs de solo lectura** (`TaskView`,
`TaskGroupView`) que únicamente exponen datos, sin lógica de negocio. Así no se mezclan ambos
enfoques.

## CQS y SOLID

- **CQS**: los comandos (`AddProject`, `AddTask`, `CheckTask`, `UncheckTask`, `SetDeadline`,
  `DeleteTask`) no devuelven valor; las consultas (`TodayTasks`, `ViewByProject`, `ViewByDate`,
  `ViewByDeadline`) no modifican estado.
- **Responsabilidad única**: cada caso de uso hace una sola cosa y el formateo/parseo queda en la
  consola.
- **Abierto/cerrado y polimorfismo**: las vistas implementan `TaskGroupQuery`. Añadir una nueva
  forma de ver o agrupar tareas consiste en crear una nueva implementación y registrarla en el
  mapa de vistas, sin tocar la lógica central.
- **Inversión de dependencias y segregación de interfaces**: el dominio define `TaskRepository`;
  la infraestructura lo implementa.

## Estrategia de pruebas

- **Pruebas de sistema** (`ApplicationTest`): alimentan la consola real con entrada/salida
  simulada y validan los mensajes y formatos exactos. Se escribieron primero para blindar el
  comportamiento original antes de refactorizar.
- **Pruebas unitarias de dominio**: `Task`, `Tasks`, `Project`, `TaskId`, `Deadline`,
  `CreationDate`.
- **Pruebas de casos de uso**: `AddTask`, `SetDeadline`, `DeleteTask`, `TodayTasks` y las vistas,
  usando el repositorio en memoria y un `Clock` fijo para que sean deterministas.

Toda la suite se ejecuta con `mvn test` y está en verde.

## Proceso iterativo

El historial de commits refleja ciclos de **pruebas → refactorización → nueva funcionalidad**:

1. Proyecto base.
2. Pruebas de sistema para blindar el comportamiento actual.
3. Refactorización de `Task` con objetos de valor.
4. Separación en dominio, aplicación e infraestructura.
5. `deadline`.
6. `today`.
7. IDs personalizables.
8. `delete`.
9. Vistas `view by project/date/deadline`.

## Decisiones de formato

- Fechas en ISO `yyyy-MM-dd`.
- Las tareas se imprimen como `    [x] <ID>: <descripción>` (o `[ ]` si están pendientes),
  manteniendo el formato original.
- `view by date` y `view by deadline` agrupan por el criterio correspondiente y muestran el título
  del grupo; las tareas sin fecha límite aparecen bajo `No deadline`.
