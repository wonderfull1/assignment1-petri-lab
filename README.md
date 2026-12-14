# Assignment 1: Petri Lab — Grow Your First Colony

## 1. What the program does
This Java program simulates a colony of microbes living inside a Petri dish over discrete time steps (ticks). Each `Microbe` tracks its name, species, energy, size, generation, and alive status, while validating all inputs so invalid values never break the object state. A `PetriDish` stores microbes in a fixed-size array, feeds them, advances time with `tick()`, tracks statistics, and compacts the array when dead microbes are removed. `Main` runs an 8-tick simulation demonstrating input validation, division, starvation, and dead-microbe removal, and `PetriTests` verifies 12 normal, boundary, and invalid test cases.

## 2. How to compile and run
From the repository root directory:

```bash
javac -d out src/*.java
java -cp out Main
java -cp out PetriTests
```

## 3. Screenshots & Class Diagram

### Main Output
![Main Output](docs/screenshots/main-output.png)

### PetriTests Output
![PetriTests Output](docs/screenshots/tests-output.png)

### UML Class Diagram
![UML Class Diagram](docs/classes.png)

## 4. Reflection
- **Why is there no setter for `species`, `energy`, and `generation`?**
  A microbe's `species` is a biological identity that cannot change after creation (which is why it is `final`). `energy` and `generation` must only change through controlled biological rules (`eat()`, `live()`, and `divide()`), so preventing direct setters protects class invariants (for example, preventing someone from resurrecting a dead microbe by setting energy to 100 or skipping generations).
- **Why does `tick()` save `before`, even though a daughter (`energy <= 50`) could not divide in its first tick anyway?**
  Saving `int before = count` guarantees that newborn daughters appended at indices `before` and onwards are completely excluded from the current tick's loops. It keeps the loop bounds fixed while `count` is growing and ensures daughters are never processed in the same tick they are born, even if division thresholds or rules change later.
- **One bug I met and how I fixed it:**
  While writing `Microbe.java`, I accidentally placed the closing curly brace `}` of the class right after the field declarations, which left the constructor outside the class and caused compiler errors on `final` fields and `this`. Moving the closing brace to the end of the file fixed the errors.

## 5. AI Use
Used AI only to understand how to use Git and upload project files to GitHub.