# Urban Planning: Harmonized Identity & Sorting (JavaBasics_Task_480_V0.1)

## 📖 Description
In advanced Java development, maintaining consistency between sorting logic and equality logic is paramount. This project demonstrates the **Synchronization of Identity Contracts**. We implement a `City` class that uses `Comparable` for population-based ranking and `equals/hashCode` for logical identity. By using a `TreeSet`, we prove that when `compareTo` returns `0` and `equals` returns `true` for the same data, the collection correctly identifies and merges duplicates, ensuring a clean and accurate urban registry.

## 📋 Requirements Compliance
- **Natural Ordering**: Implemented `Comparable<City>` to sort by `cityPopulation` (ascending).
- **Logical Equality**: Overrode `equals()` and `hashCode()` based on both `cityName` and `cityPopulation`.
- **Set Integrity**: Demonstrated that `TreeSet` correctly uses the `Comparable` contract to prevent duplicate entries.
- **Clean Code Architecture**: Maintained strict separation of concerns and followed the established documentation template.

## 🚀 Architectural Stack
- Java 8+ (Collections Framework, TreeSet)

## 🏗️ Implementation Details
- **City**: The model class with unified sorting and identity logic.
- **UrbanPlannerApp**: The execution class verifying the uniqueness of sorted data.

## 📋 Expected result
```text
Total unique cities in registry: 1
```

## 💻 Code Example

Project Structure:

    JavaBasics_Task_480/
    ├── src/
    │   └── com/yurii/pavlenko/
    │                 ├── app/
    │                 │   └── UrbanPlannerApp.java
    │                 └── urban/
    │                     └── models/
    │                         └── City.java
    ├── LICENSE
    ├── TASK.md
    ├── THEORY.md
    └── README.md

Code
```java
package com.yurii.pavlenko.app;

import com.yurii.pavlenko.urban.models.City;
import java.util.TreeSet;

public class UrbanPlannerApp {

    public static void main(String[] args) {

        City city1 = new City("Springfield", 100000);
        City city2 = new City("Springfield", 100000);

        TreeSet<City> cityRegistry = new TreeSet<>();
        cityRegistry.add(city1);
        cityRegistry.add(city2);

        System.out.println("Total unique cities in registry: " + cityRegistry.size());
    }
}
```
```java
package com.yurii.pavlenko.urban.models;

import java.util.Objects;

public class City implements Comparable<City> {
    private final String cityName;
    private final int cityPopulation;

    public City(String cityName, int cityPopulation) {
        this.cityName = cityName;
        this.cityPopulation = cityPopulation;
    }

    @Override
    public int compareTo(City other) {
        return Integer.compare(this.cityPopulation, other.cityPopulation);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        City city = (City) o;
        return cityPopulation == city.cityPopulation &&
                Objects.equals(cityName, city.cityName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(cityName, cityPopulation);
    }

    @Override
    public String toString() {
        return cityName + " (Pop: " + cityPopulation + ")";
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
