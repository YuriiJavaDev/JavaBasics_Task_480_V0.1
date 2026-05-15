### You are a cartographer and urban planner developing a complex system for managing city data. This system must recognize truly unique cities and also be able to rank them by population.

#### - First, define your City class. Each city will be characterized by its cityName (a string) and cityPopulation (an integer). To enable ranking by population, your City class must implement the Comparable<City> interface. Inside its compareTo method, instruct it to compare cities exclusively by their cityPopulation, ordering them from least populous to most populous.

#### - But that's not all! To ensure your system truly understands what makes two cities "the same," regardless of their different locations in memory, you must carefully override the equals and hashCode methods. A City object should only be considered equal to another if both its cityName and cityPopulation match. This is critical for collections that enforce uniqueness.

#### - Now for a practical demonstration. In your main method, create two separate City objects. It's important that you assign the same cityName and cityPopulation values ​​to both. Then, create a TreeSet—a special collection that automatically sorts its elements and rejects duplicates, relying on your implementations of compareTo, equals, and hashCode. Add both of your seemingly identical City objects to this TreeSet. Finally, query the TreeSet for its current size and display that number on the screen. If all your implementations of Comparable, equals, and hashCode are in perfect harmony, the TreeSet should confidently report that it contains only one unique city.

```java

import java.util.Objects;
import java.util.TreeSet;

public class UrbanPlannerApp {
    public static void main(String[] args) {
        // Create two different City objects with identical field values
        City city1 = new City("Springfield", 100_000);
        City city2 = new City("Springfield", 100_000);
        
        // TreeSet automatically sorts elements and doesn't add duplicates
        // (an element with compareTo == 0 is considered a duplicate)
        TreeSet<City> cities = new TreeSet<>();
        cities.add(city1);
        cities.add(city2);
        
        // Expect a size of 1, since the cities are identical in all fields
        System.out.println(cities.size());
    }
}
```
