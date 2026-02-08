# Random Generator Statistics (Generator.java)

This program generates random double values in the range [0, 1) using:
- java.util.Random
- Math.random()
- java.util.concurrent.ThreadLocalRandom

For sample sizes 10, 100, 1000 it calculates descriptive statistics:
- n
- mean
- sample standard deviation (n-1)
- minimum
- maximum

It prints a table with a total of 9 results (3 sample sizes × 3 generators).

## How to run
```bash
javac Generator.java
java Generator
