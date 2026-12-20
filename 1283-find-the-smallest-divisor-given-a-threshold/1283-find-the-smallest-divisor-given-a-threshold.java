class Solution {
    public int diviser(int[] nums, int mid) {
        int sum = 0;
        for (int n : nums) {
            sum += Math.ceil((double) n / (double) mid);
        }
        return sum;
    }

    public int smallestDivisor(int[] nums, int threshold) {

        int low = 1;
        int high = 0;
        for (int n : nums) {
            high = Math.max(n, high);
        }
        int ans = -1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (diviser(nums, mid) <= threshold) {
                ans = mid;
                high = mid - 1;

            } else {
                low = mid + 1;
            }
        }
        return ans;
    }
}