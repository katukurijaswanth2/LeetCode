
// class Solution {
//     public int[] searchRange(int[] nums, int target) {
//         Map<Integer, List<Integer>> map = new HashMap<>();

//         map.put(target, new ArrayList<>());

//         for (int i = 0; i < nums.length; i++) {
//             if (nums[i] == target) {
//                 map.get(target).add(i);

//             }
//             if(nums[i]>target) break;
//         }

//         List<Integer> li = map.get(target);

//         if (li.isEmpty()) {
//             return new int[]{-1, -1};
//         }

//         int first = li.get(0);
//         int last = li.get(li.size() - 1);

//         return new int[]{first, last};
//     }
// }

class Solution {
    public int[] searchRange(int[] nums, int target) {

        int first = lowerBound(nums, target);

        if (first == nums.length || nums[first] != target) {
            return new int[]{-1, -1};
        }

        int last = upperBound(nums, target) - 1;

        return new int[]{first, last};
    }

    int lowerBound(int[] nums, int target) {
        int start = 0;
        int end = nums.length;

        while (start < end) {
            int mid = start + (end - start) / 2;

            if (nums[mid] >= target) {
                end = mid;
            } else {
                start = mid + 1;
            }
        }

        return start;
    }

    int upperBound(int[] nums, int target) {
        int start = 0;
        int end = nums.length;

        while (start < end) {
            int mid = start + (end - start) / 2;

            if (nums[mid] > target) {
                end = mid;
            } else {
                start = mid + 1;
            }
        }

        return start;
    }
}
