# Database & Storage in Compose Desktop

Build a Contact Manager with Exposed ORM and SQLite — Kotlin Desktop Lesson 09.

## Source Files

| File | Description |
|------|-------------|
| `Database.kt` | Contacts IntIdTable schema + initDatabase() with SQLite |
| `ContactRepository.kt` | Contact data class + 5 CRUD functions (all in transactions) |
| `AppContent.kt` | Scaffold, search, LazyColumn, ContactCard, ContactDialog |
| `Main.kt` | initDatabase + Window with darkColorScheme |

## Usage

```bash
./gradlew run
```

Requires Java 17+ (JDK).

## Topics Covered

- Exposed IntIdTable for schema definition with typed columns
- Database.connect() with SQLite JDBC driver
- SchemaUtils.create() for automatic table creation
- Transaction blocks wrapping all database operations
- CRUD: selectAll, insert, update, deleteWhere
- Search with SQL LIKE queries
- Scaffold with FloatingActionButton for material layout
- LazyColumn for efficient scrollable lists
- AlertDialog with OutlinedTextField for data entry forms
- State refresh pattern: re-query after mutations

## Tech Stack

- Kotlin 2.1.0
- Compose Multiplatform 1.7.3
- Material3
- Exposed ORM 0.56.0
- SQLite JDBC 3.47.1.0
- Gradle 8.10

Taught by CelesteAI
