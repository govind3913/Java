package streams;

import java.util.Arrays;

public class StreamsExamples {

    static void main(String[] args) {
        // Example of using Java Streams to filter and process a list of integers
        int[] numbers = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        System.out.println("Sum: " + Arrays.stream(numbers).sum());
        System.out.println("Average: " + Arrays.stream(numbers).average().orElse(0));
        System.out.println("Max Value from the Array: " + Arrays.stream(numbers).max().orElse(0));
        System.out.println("Min Value from the Array: " + Arrays.stream(numbers).min().orElse(0));

    }


}
