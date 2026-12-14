package ds;

import java.util.ArrayList;

public class Nqeens {



        // Recursive function to place queens
        static void placeQueens(int i, int[] cols, int[] leftDiagonal,
                                int[] rightDiagonal, ArrayList<Integer> cur,
                                ArrayList<ArrayList<Integer>> result) {
            int n = cols.length;

            // base case: If all queens are placed
            if (i == n) {
                result.add(new ArrayList<>(cur));
                return;
            }

            // Consider the row and try placing
            // queen in all columns one by one
            for (int j = 0; j < n; j++) {

                // Check if the queen can be placed
                if (cols[j] == 1 || rightDiagonal[i + j] == 1 ||
                        leftDiagonal[i - j + n - 1] == 1)
                    continue;

                // mark the cell occupied
                cols[j] = 1;
                rightDiagonal[i + j] = 1;
                leftDiagonal[i - j + n - 1] = 1;
                cur.add(j + 1);

                placeQueens(i + 1, cols, leftDiagonal, rightDiagonal, cur, result);

                // remove the queen from current cell
                cur.remove(cur.size() - 1);
                cols[j] = 0;
                rightDiagonal[i + j] = 0;
                leftDiagonal[i - j + n - 1] = 0;
            }
        }

        // Function to find the solution
        // to the N-Queens problem
        static ArrayList<ArrayList<Integer>> nQueen(int n) {

            // array to mark the occupied cells
            int[] cols = new int[n];
            int[] leftDiagonal = new int[n * 2];
            int[] rightDiagonal = new int[n * 2];
            ArrayList<Integer> cur = new ArrayList<>();
            ArrayList<ArrayList<Integer>> result = new ArrayList<>();

            // Place queens
            placeQueens(0, cols, leftDiagonal, rightDiagonal, cur, result);

            return result;
        }

        public static void main(String[] args) {
            int n = 4;
            ArrayList<ArrayList<Integer>> ans = nQueen(n);
            for (ArrayList<Integer> a : ans) {
                for (int i : a) {
                    System.out.print(i + " ");
                }
                System.out.println();
            }
        }

}
