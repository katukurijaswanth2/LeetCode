
class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int start = 0;
        int end = 0;
        int ans = 0;

        for (int n : weights) {
            start = Math.max(n, start);
            end += n;
        }

        while (start <= end) {
            int mid = start + (end - start) / 2;

            if (isValid(weights, days, mid)) {
                ans = mid;
                end = mid - 1;
            } else {
                start = mid + 1;
            }
        }

        return ans;
    }

    public boolean isValid(int[] weights, int days, int val) {
        int currentLoad = 0;
        int ships = 1;

        for (int i = 0; i < weights.length; i++) {
            if (weights[i] > val) {
                return false;
            }

            if (currentLoad + weights[i] <= val) {
                currentLoad += weights[i];
            } else {
                ships++;
                currentLoad = weights[i];
            }
        }

        return ships <= days;
    }
}
