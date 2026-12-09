class Solution {
    public int findMin(int[] nums) {
        int start = 0;
        int end = nums.length - 1;
        int ans = Integer.MAX_VALUE;

        while (start <= end) {
            int mid = start + (end - start) / 2;

            // Case 1: All three elements are equal
            if (nums[start] == nums[mid] && nums[mid] == nums[end]) {
                ans = Math.min(ans, nums[start]);
                start++;
                end--;
                continue;
            }

            // Case 2: Entire search space is sorted
            if (nums[start] < nums[end]) {
                ans = Math.min(ans, nums[start]);
                break;
            }

            // Case 3: Left half is sorted
            if (nums[start] <= nums[mid]) {
                ans = Math.min(ans, nums[start]);
                start = mid + 1;
            }

            // Case 4: Right half contains the minimum
            else {
                ans = Math.min(ans, nums[mid]);
                end = mid - 1;
            }
        }

        return ans;
    }
}