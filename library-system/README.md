# Library Management System (Java)

A console-based Java 17+ application to manage books and members.

## Features
- Catalog listing, keyword search (title/author), genre statistics.
- Issue / return books with business rules (no double-issue, max 2 books per member)
- Custom checked exception, enums, collections, Streams, Optional, switch expressions
- Dependency-free unit tests

## Structure
src/com/library/{Main, model/, service/, exception/}
test/com/library/LibraryServiceTest.java

## Build & Run
    mkdir out
    javac -d out $(find src test -name "*.java")
    java -cp out com.library.Main                    # run the app
    java -cp out com.library.LibraryServiceTest      # run tests
