# IS421: Object Oriented Database Project — GearVerse

A simple Object-oriented Database Management System for **GearVerse** (a gaming products store), built with **Java**, **JPA** and **ObjectDB** in **Eclipse IDE**.

## Features
- **3 Entity types:** `Customer`, `Product`, `CustomerOrder`
  - `Customer` 1 ── * `CustomerOrder` * ── 1 `Product` (`@OneToMany` / `@ManyToOne`)
- **CRUD operations** (`DB.java`) using `EntityManagerFactory` and `EntityManager` with transactions (begin, commit, rollback)
- **Queries (JPQL):**
  - `Query` (untyped) and `TypedQuery`
  - Named queries (`@NamedQuery`, `@NamedQueries`)
  - Parameterized queries: named parameters (`:name`) and ordinal parameters (`?1`)
  - Aggregate queries: `COUNT`, `SUM`, `AVG`, `MIN`, `MAX`
- **GUI (Bonus):** Swing interface (`GUI.java`) to add, update, delete, find and query the database

## Project structure
```
ODB/
└── src/
    └── odb_test/
        ├── Customer.java
        ├── Product.java
        ├── CustomerOrder.java
        ├── DB.java      (CRUD operations + queries)
        ├── Main.java    (console demo)
        └── GUI.java     (Bonus GUI)
objectdb-2.9.x/
└── db/
    └── odbtest.odb      (the database)
```

## How to run
1. Install the JDK and Eclipse IDE, and extract ObjectDB.
2. Add `objectdb.jar` (from ObjectDB's `bin` folder) to the project's Build Path → Libraries → Classpath → Add External JARs.
3. Run `Main.java` for the console demo, or `GUI.java` for the graphical interface.
4. Open `odbtest.odb` with ObjectDB's `explorer.exe` to view the database in table/tree form.

## Team members
- Mohamed Mahmoud Marie Ali (G2)
- Mostafa Mahmoud Marie Ali (G2)
- Alansary Fouad Mahmoud (G1)

## Supervised by
- Dr. Ahmed Said

## Teaching Assistants
- Eng. Eman Rady
- Eng. Shahd Mostafa
