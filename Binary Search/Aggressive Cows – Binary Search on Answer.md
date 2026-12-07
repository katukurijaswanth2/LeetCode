# Aggressive Cows – Binary Search on Answer

## Problem Statement

Given an integer array `arr[]` representing the positions of stalls and an integer `k` representing the number of aggressive cows.

Place the cows in the stalls such that the **minimum distance between any two cows is maximized**.

Return the maximum possible minimum distance.

## Example 1

**Input:**
```text
arr = [1, 2, 4, 8, 9]
k = 3
```

**Output:**
```text
3
```

**Explanation:**

- Place the first cow at position `1`.
- Place the second cow at position `4`.
- Place the third cow at position `8`.

Distances are:
- 4 - 1 = 3
- 8 - 4 = 4
- 8 - 1 = 7

The minimum distance is `3`, which is the maximum possible answer.

## Example 2

**Input:**
```text
arr = [10, 1, 2, 7, 5]
k = 3
```

**Output:**
```text
4
```

**Explanation:**

Place the cows at positions `1`, `5`, and `10`.

The minimum distance is `4`, which is the maximum possible answer.

## Constraints

- `arr.length <= 10^6`
- `0 <= arr[i] <= 10^8`
- `2 <= k <= arr.length`
- All stall positions are distinct.

## Approach: Binary Search on Answer + Greedy

### 1. Sort the Array

First, sort the array so that stall positions are in increasing order.

### 2. Apply Binary Search

We need to maximize the minimum distance between cows.

- `start = 1` (minimum possible distance).
- `end = maximum stall position - minimum stall position`.

Calculate the middle distance:

```java
int mid = start + (end - start) / 2;
```

### 3. Check Whether We Can Place the Cows

Create a helper function `canWePlace()`.

- Place the first cow at the first stall.
- Check the distance between the current stall and the last stall where a cow was placed.
- If the distance is greater than or equal to `mid`, place the next cow.
- Continue until all stalls are checked.
- If we can place at least `k` cows, return `true`; otherwise, return `false`.

### 4. Update Binary Search

- If we can place all cows, store `mid` as the answer and search for a larger distance.
- Otherwise, search for a smaller distance.

Finally, return the maximum possible minimum distance.

## Java Code

```java
import java.util.Arrays;

class Solution {

    public boolean canWePlace(int[] arr, int minDistance, int totalCows) {

        int lastCowPosition = arr[0];
        int placedCows = 1;

        for (int i = 1; i < arr.length; i++) {

            if (arr[i] - lastCowPosition >= minDistance) {
                placedCows++;
                lastCowPosition = arr[i];
            }
        }

        return placedCows >= totalCows;
    }

    public int aggressiveCows(int[] arr, int k) {

        int answer = 0;

        Arrays.sort(arr);

        int totalStalls = arr.length;

        int start = 1;
        int end = arr[totalStalls - 1] - arr[0];

        while (start <= end) {

            int mid = start + (end - start) / 2;

            if (canWePlace(arr, mid, k)) {
                answer = mid;
                start = mid + 1;
            }
            else {
                end = mid - 1;
            }
        }

        return answer;
    }
}
```

## Complexity Analysis

**Time Complexity:**

- Sorting: `O(N log N)`
- Binary Search: `O(log(maxDistance))`
- Checking placement: `O(N)` per binary search iteration.

Overall: `O(N log N + N * log(maxDistance))`

**Space Complexity:**
- `O(1)` auxiliary space, excluding sorting implementation details.

## Important Concepts Learned

- Binary Search on Answer
- Greedy Algorithm
- Sorting
- Finding Maximum of Minimum
- Monotonic Search Space

## Problem Details

| Property | Value |
|---|---|
| Problem | Aggressive Cows |
| Difficulty | Medium |
| Topic | Binary Search |
| Pattern | Binary Search on Answer |
| Approach | Greedy + Binary Search |
| Status | Solved |

**Key Takeaway:** Whenever a problem asks you to maximize the minimum value, think about Binary Search on Answer.