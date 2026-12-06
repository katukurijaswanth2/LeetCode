import java.util.Arrays;

class Solution {

    public int[] convertTo1D(int[][] grid) {

        int n = grid.length;
        int[] arr = new int[n * n];

        int k = 0;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                arr[k++] = grid[i][j];
            }
        }

        return arr;
    }

    public int[] findMissingAndRepeatedValues(int[][] grid) {

        int[] arr = convertTo1D(grid);

        Arrays.sort(arr);

        int[] result = new int[2];

        int expected = 1;

        for (int i = 0; i < arr.length; i++) {

            // Find repeated number
            if (i < arr.length - 1 && arr[i] == arr[i + 1]) {
                result[0] = arr[i];
            }

            // Find missing number
            else if (arr[i] == expected) {
                expected++;
            }
        }

        result[1] = expected;

        return result;
    }
}