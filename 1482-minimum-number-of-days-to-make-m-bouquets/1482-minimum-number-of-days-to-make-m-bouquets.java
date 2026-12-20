class Solution {
    public boolean Days(int[] bloomDay, int mid, int m, int k) {
        int count = 0;
        int No_of_days = 0;

        for (int i = 0; i < bloomDay.length; i++) {
            if (bloomDay[i] <= mid) {
                count++;

            } else {
                No_of_days += count / k;
                count = 0;
            }
        }
        No_of_days += (count / k);
        return No_of_days >= m;
    }

    public int minDays(int[] bloomDay, int m, int k) {

        int low = 1;
        int high = 0;
        int ans = -1;

        for (int n : bloomDay) {
            high = Math.max(n, high);
        }
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (Days(bloomDay, mid, m, k)) {
                high = mid - 1;
                ans = mid;
            } else {
                low = mid + 1;
            }
        }
        return ans;
    }
}