# Simple CSV

A simple, annotation-driven Java library for mapping CSV files to POJOs.

## Purpose

`SimpleCsv` is a lightweight Java library designed for one primary purpose: to make reading CSV data into a list of Java objects as simple as possible. If you have a straightforward CSV file and a corresponding Plain Old Java Object (POJO), you can parse it in one line of code, without complex configurations.

This library is ideal for:
- Quickly importing data from CSV files in small to medium-sized applications.
- Prototyping and data migration tasks.
- Projects where you want to avoid heavy dependencies for simple tasks.

## Features

- **Annotation-Driven:** Map CSV columns to Java fields using the simple `@CsvColumn` annotation.
- **Header-Based Mapping:** Automatically maps columns based on the header names in the CSV file.
- **Lightweight:** No transitive dependencies, keeping your project lean.
- **Basic Type Conversion:** Out-of-the-box support for `String`, `int`, `long`, `double`, and `boolean`.

## Usage Guide

### 1. Add as a Dependency (Placeholder)

To use `SimpleCsv`, add it as a dependency to your `pom.xml`.

*(Note: The library is not yet deployed to a public repository like Maven Central. To use it, you would need to build it locally and install it in your local Maven repository.)*

```xml
<dependency>
    <groupId>com.shrikarak</groupId>
    <artifactId>simple-csv</artifactId>
    <version>1.0.0</version>
</dependency>
```

### 2. Create Your Java Object (POJO)

Create a class and annotate the fields you want to map with `@CsvColumn`. The `name` attribute of the annotation must match the corresponding header in your CSV file.

**Example `Person.java`:**
```java
package com.example.myapp;

import com.shrikarak.simplecsv.CsvColumn;

public class Person {

    @CsvColumn(name = "id")
    private int personId;

    @CsvColumn(name = "name")
    private String fullName;

    @CsvColumn(name = "email")
    private String emailAddress;

    // Standard getters and setters...

    @Override
    public String toString() {
        return "Person{"
                + "personId=" + personId + ", "
                + "fullName='" + fullName + "'" + ", "
                + "emailAddress='" + emailAddress + "'"
                + '}'
    }
}
```

### 3. Parse the CSV File

Instantiate `CsvMapper` and call the `parse` method with your CSV content and the class type.

**Example:**
```java
import com.shrikarak.simplecsv.CsvMapper;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        String csvData = "id,name,email\n" +
                         "1,John Doe,john.doe@example.com\n" +
                         "2,Jane Smith,jane.smith@example.com";

        CsvMapper mapper = new CsvMapper();

        try {
            List<Person> people = mapper.parse(csvData, Person.class);
            people.forEach(System.out::println);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
```

**Output:**
```
Person{personId=1, fullName='John Doe', emailAddress='john.doe@example.com'}
Person{personId=2, fullName='Jane Smith', emailAddress='jane.smith@example.com'}
```

## Building from Source

To build the library locally, you need Apache Maven.

1.  **Clone the repository:**
    ```bash
    git clone https://github.com/shrikarak/simple-csv-java.git
    cd simple-csv-java
    ```

2.  **Build with Maven:**
    ```bash
    mvn clean install
    ```
    This will build the JAR and install it in your local `.m2` repository, making it available to your other local projects.

## License

This project is licensed under the MIT License. See the `LICENSE` file for details.
