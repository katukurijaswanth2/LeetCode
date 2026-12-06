
import java.util.Set;
import java.util.HashSet;

class Solution {
    public int[] findMissingAndRepeatedValues(int[][] grid) {

        Set<Integer> values = new HashSet<>();

        int n = grid.length;
        int totalEle = n * n;

        int a = 0;
        int b = 0;
        int gridSum = 0;

        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[i].length; j++) {

                gridSum = gridSum + grid[i][j];

                if (!values.add(grid[i][j])) {
                    a = grid[i][j];
                }
            }
        }

        int exceptedSum = totalEle * (totalEle + 1) / 2;

        b = exceptedSum + a - gridSum;

        return new int[]{a, b};
    }
}
