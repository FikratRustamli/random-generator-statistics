/*
 * Name: Fikrat Rustamli
 * Project: Random Number Generator Statistics
 * Class: Object Oriented Analysis & Design
 */

import java.util.ArrayList;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

/*
 * EXAMPLE (highlight): A class definition
 * Accessibility (highlight): public class -> accessible from outside the package/class
 */
public class Generator {

    // EXAMPLE (highlight): A class attribute (field)
    // Accessibility (highlight): private -> only accessible inside this class
    private String currentGeneratorName = "";

    // Constants to select which random number generator to use
    private static final int GEN_JAVA_UTIL_RANDOM = 1;
    private static final int GEN_MATH_RANDOM = 2;
    private static final int GEN_THREAD_LOCAL_RANDOM = 3;

    // "Selected values of n" (3 values -> 3x3 = 9 results total)
    private static final int[] SAMPLE_SIZES = {10, 100, 1000};

    /*
     * EXAMPLE (highlight): A method definition
     * Creates and returns an ArrayList of n random numbers using one of the 3 RNG approaches.
     *
     * @param n number of random doubles to generate
     * @param randNumGen which generator to use (1, 2, or 3)
     * @return ArrayList of n random doubles in [0, 1)
     */
    public ArrayList<Double> populate(int n, int randNumGen) {
        ArrayList<Double> values = new ArrayList<>(n);

        // EXAMPLE (highlight): Object instantiation
        // We instantiate Random only when that generator is selected.
        Random r = null;
        if (randNumGen == GEN_JAVA_UTIL_RANDOM) {
            r = new Random(); // object instantiation
        }

        for (int i = 0; i < n; i++) {
            double x;

            if (randNumGen == GEN_JAVA_UTIL_RANDOM) {
                x = r.nextDouble(); // [0, 1)
            } else if (randNumGen == GEN_MATH_RANDOM) {
                x = Math.random(); // [0, 1)
            } else if (randNumGen == GEN_THREAD_LOCAL_RANDOM) {
                x = ThreadLocalRandom.current().nextDouble(0.0, 1.0); // [0, 1)
            } else {
                // fallback if an invalid generator code is used
                x = Math.random();
            }

            values.add(x);
        }

        return values;
    }

    /*
     * Calculates and returns: [n, mean, stddev, min, max]
     * stddev is SAMPLE standard deviation (dividing by n-1).
     *
     * @param randomValues list of random doubles
     * @return ArrayList in order: [n, mean, stddev, min, max]
     */
    public ArrayList<Double> statistics(ArrayList<Double> randomValues) {
        int n = randomValues.size();

        double sum = 0.0;
        double min = Double.POSITIVE_INFINITY;
        double max = Double.NEGATIVE_INFINITY;

        for (double v : randomValues) {
            sum += v;
            if (v < min) min = v;
            if (v > max) max = v;
        }

        double mean = (n > 0) ? (sum / n) : 0.0;

        // Sample standard deviation:
        // s = sqrt( sum((xi - mean)^2) / (n - 1) )
        double sumSq = 0.0;
        for (double v : randomValues) {
            double diff = v - mean;
            sumSq += diff * diff;
        }

        double stddev;
        if (n <= 1) {
            stddev = 0.0; // avoids division by zero
        } else {
            double variance = sumSq / (n - 1);
            stddev = Math.sqrt(variance);
        }

        ArrayList<Double> results = new ArrayList<>(5);
        results.add((double) n);
        results.add(mean);
        results.add(stddev);
        results.add(min);
        results.add(max);

        return results;
    }

    /*
     * Displays the results in a tabular format in the system console.
     * With or without a header (headerOn).
     *
     * results format: [n, mean, stddev, min, max]
     *
     * @param results statistics results
     * @param headerOn whether to print the header
     */
    public void display(ArrayList<Double> results, boolean headerOn) {
        if (headerOn) {
            System.out.printf("%-8s %-24s %-10s %-10s %-10s %-10s%n",
                    "n", "generator", "mean", "stddev", "min", "max");
            System.out.println("-----------------------------------------------------------------------");
        }

        System.out.printf("%-8.0f %-24s %-10.5f %-10.5f %-10.5f %-10.5f%n",
                results.get(0),
                currentGeneratorName,
                results.get(1),
                results.get(2),
                results.get(3),
                results.get(4));
    }

    /*
     * Calls populate(), statistics(), and display() for all combinations
     * of n values and random number generators.
     * Total results: 3 n-values * 3 generators = 9 rows.
     */
    public void execute() {
        boolean headerPrinted = false;

        int[] generators = {GEN_JAVA_UTIL_RANDOM, GEN_MATH_RANDOM, GEN_THREAD_LOCAL_RANDOM};

        for (int n : SAMPLE_SIZES) {
            for (int gen : generators) {
                currentGeneratorName = generatorName(gen);

                ArrayList<Double> values = populate(n, gen);
                ArrayList<Double> stats = statistics(values);

                display(stats, !headerPrinted);
                headerPrinted = true;
            }
        }
    }

    // Helper method (keeps code clean)
    // Accessibility (highlight): private -> not accessible outside this class
    private String generatorName(int gen) {
        if (gen == GEN_JAVA_UTIL_RANDOM) return "java.util.Random";
        if (gen == GEN_MATH_RANDOM) return "Math.random()";
        if (gen == GEN_THREAD_LOCAL_RANDOM) return "ThreadLocalRandom";
        return "Unknown";
    }

    /*
     * main method must be minimal (per assignment).
     *
     * EXAMPLE (highlight): Object instantiation (new Generator())
     */
    public static void main(String[] args) {
        Generator g = new Generator(); // object instantiation
        g.execute();
    }
}
