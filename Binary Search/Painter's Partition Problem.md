# Painter's Partition Problem

**Difficulty:** Hard

**Topic:** Binary Search on Answer + Greedy

## Java Solution

```java
class Solution {

    public int minTime(int[] arr, int k) {

        int start = 0;
        int end = 0;
        int answer = 0;

        // Find the minimum and maximum possible time
        for (int boardLength : arr) {
            start = Math.max(start, boardLength);
            end = end + boardLength;
        }

        // Apply Binary Search
        while (start <= end) {

            int mid = start + (end - start) / 2;

            if (isValid(arr, k, mid)) {
                answer = mid;
                end = mid - 1;
            }
            else {
                start = mid + 1;
            }
        }

        return answer;
    }

    public boolean isValid(int[] arr, int totalPainters, int maxTime) {

        int painters = 1;
        int currentPaintedLength = 0;

        for (int i = 0; i < arr.length; i++) {

            if (currentPaintedLength + arr[i] <= maxTime) {
                currentPaintedLength = currentPaintedLength + arr[i];
            }
            else {
                painters++;
                currentPaintedLength = arr[i];
            }
        }

        return painters <= totalPainters;
    }
}
```

## Example 1

**Input:**
```text
arr = [5, 10, 30, 20, 15]
k = 3
```

**Output:**
```text
35
```

**Explanation:**

- Painter 1 → [5, 10] = 15
- Painter 2 → [30] = 30
- Painter 3 → [20, 15] = 35

Minimum time required = 35.

## Example 2

**Input:**
```text
arr = [10, 20, 30, 40]
k = 2
```

**Output:**
```text
60
```

**Explanation:**

- Painter 1 → [10, 20, 30] = 60
- Painter 2 → [40] = 40

Minimum time required = 60.

## Example 3

**Input:**
```text
arr = [100, 200, 300, 400]
k = 1
```

**Output:**
```text
1000
```

**Explanation:**

Only one painter is available, so all boards must be painted by that painter.

## Approach: Binary Search on Answer + Greedy

### 1. Find the Search Space

- `start` = Maximum board length.
- `end` = Sum of all board lengths.

Why?

- One painter must paint at least the longest board.
- In the worst case, one painter paints all boards.

### 2. Apply Binary Search

Calculate the middle value:

```java
int mid = start + (end - start) / 2;
```

Here, `mid` represents the maximum time allowed for each painter.

### 3. Check Whether the Allocation Is Valid

Using the `isValid()` function:

- Start with one painter.
- Keep assigning consecutive boards to the current painter.
- If adding the next board exceeds `maxTime`, assign that board to a new painter.
- Count the number of painters required.
- If the required painters are less than or equal to `k`, the allocation is valid.

### 4. Update Binary Search

- If the allocation is valid, store the answer and search for a smaller time.
- Otherwise, increase the minimum time.

Finally, return the minimum possible time.

## Complexity Analysis

**Time Complexity:**

- Finding the search space: `O(N)`
- Binary Search: `O(log(sum of array))`
- Checking validity: `O(N)` per iteration.

Overall: `O(N * log(sum of array))`

**Space Complexity:** `O(1)` auxiliary space.

## Important Concepts Learned

- Binary Search on Answer
- Greedy Algorithm
- Contiguous Array Partitioning
- Finding Minimum of Maximum
- Monotonic Search Space

## Problem Details

| Property | Value |
|---|---|
| Problem | Painter's Partition |
| Difficulty | Hard |
| Topic | Binary Search |
| Pattern | Binary Search on Answer |
| Approach | Greedy + Binary Search |
| Status | Solved |

**Key Takeaway:** Whenever a problem asks you to minimize the maximum value, think about Binary Search on Answer.