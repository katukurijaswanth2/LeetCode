class Solution {
    public boolean minEle(int[] piles, int mid, int hours) {
        int minH = 0;

        for (int i = 0; i < piles.length; i++) {
            minH += Math.ceil((double) piles[i] / mid);
        }

        return minH <= hours;
    }

    public int minEatingSpeed(int[] piles, int h) {
       int low = 1;
        int ans = -1;
        int high = 0;

        for (int i = 0; i < piles.length; i++) {
            high = Math.max(high, piles[i]);
        }

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (minEle(piles, mid, h)) {
                ans = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        return ans;
    }
    
}