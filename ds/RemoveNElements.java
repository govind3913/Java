package ds;

import java.util.Arrays;

public class RemoveNElements {

    public static int[] removeGroups(int[] arr) {

        int n = arr.length;

        int[] values = new int[n];
        int[] counts = new int[n];

        int top = -1;
        int i = 0;

        while (i < n) {

            int current = arr[i];
            int count = 0;

            // Find consecutive occurrences
            while (i < n && arr[i] == current) {
                count++;
                i++;
            }

            // Groups of 3 or more are removed
            if (count >= 3) {
                continue;
            }

            // Merge with the previous group if equal
            if (top >= 0 && values[top] == current) {

                counts[top] += count;

                // Remove if merged group reaches 3
                if (counts[top] >= 3) {
                    top--;
                }

            } else {

                top++;
                values[top] = current;
                counts[top] = count;
            }
        }

        // Build final result
        int[] result = new int[top + 1];
        int index = 0;

        for (int j = 0; j <= top; j++) {
            for (int k = 0; k < counts[j]; k++) {
                result[index++] = values[j];
            }
        }

        return result;
    }

    static void main(String[] args) {

        int[] input = {5, 7, 7, 7, 8, 4, 4,5, 5, 6, 6, 6, 5, 4,9};

        int[] result = removeGroups(input);

        System.out.println(Arrays.toString(result));
    }
}
