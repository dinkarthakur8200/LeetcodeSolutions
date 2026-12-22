# 📘 Difference Array – Range Update Queries

## 🧩 Problem: Point Counts After Range Updates

**Problem Statement**

Given an integer `n`, representing the number of points numbered from `0` to `n-1`, and a 2D array `intervals[][]`, where:

```java
intervals[i] = [l, r, count]
```

Each operation adds `count` to every point in the inclusive range `[l, r]`.

Initially, every point contains `0`.

Return an array containing the final count at every point after applying all operations.

---

## 1. Understanding the Problem

### Example 1

**Input:**

```java
n = 5

intervals = {
    {0, 1, 9},
    {1, 3, 5},
    {2, 4, 7}
}
```

Initially:

```text
Index:   0   1   2   3   4
Count:   0   0   0   0   0
```

**Operation 1:** `[0, 1, 9]`

Add `9` to indices 0 and 1.

```text
[9, 9, 0, 0, 0]
```

**Operation 2:** `[1, 3, 5]`

Add `5` to indices 1, 2 and 3.

```text
[9, 14, 5, 5, 0]
```

**Operation 3:** `[2, 4, 7]`

Add `7` to indices 2, 3 and 4.

```text
[9, 14, 12, 12, 7]
```

**Final Output:**

```java
[9, 14, 12, 12, 7]
```

---

## 2. Identify the DSA Pattern

<pattern>Difference Array + Prefix Sum</pattern>

This problem belongs to the **Range Update Queries** pattern.

Whenever a problem asks you to:

- Perform multiple range updates.
- Add or subtract a value over a continuous range.
- Calculate the final value at every index.
- Handle a large number of operations efficiently.

Think about using a **Difference Array**.

### Why not use the Brute Force approach?

For every interval `[l, r, count]`, we could iterate from `l` to `r` and update every element.

```java
for (int[] interval : intervals) {

    int l = interval[0];
    int r = interval[1];
    int count = interval[2];

    for (int i = l; i <= r; i++) {
        result[i] += count;
    }
}
```

**Problem with this approach:**

If there are `m` intervals and each interval covers almost `n` elements, the complexity becomes:

```text
Time Complexity: O(m * n)
```

With `n` and `m` up to `10^5`, this can become too slow.

We need a better approach.

---

## 3. Core Concept: Difference Array

A Difference Array helps us perform range updates in constant time.

Instead of updating every element between `l` and `r`, we update only two positions.

For an operation:

```text
[l, r, count]
```

Perform:

```java
diff[l] += count;
diff[r + 1] -= count;
```

### Why does this work?

Consider:

```text
n = 5
Update = [1, 3, 5]
```

Initially:

```text
Index:  0  1  2  3  4  5
Diff:   0  0  0  0  0  0
```

Apply:

```java
diff[1] += 5;
diff[4] -= 5;
```

Now:

```text
Index:  0  1  2   3   4  5
Diff:   0  5  0   0  -5  0
```

Notice that:

- At index `1`, we start adding `5`.
- At index `4`, we stop adding `5`.

When we calculate the prefix sum, the value `5` automatically propagates through indices `1`, `2`, and `3`.

This is the main idea behind a Difference Array.

---

## 4. Complete Java Solution

```java
class Solution {

    public int[] pointCounts(int n, int[][] intervals) {

        // Step 1: Create a difference array
        int[] diff = new int[n + 1];

        // Step 2: Process all range update operations
        for (int[] interval : intervals) {

            int l = interval[0];
            int r = interval[1];
            int count = interval[2];

            // Start adding count at index l
            diff[l] += count;

            // Stop adding count after index r
            diff[r + 1] -= count;
        }

        // Step 3: Calculate prefix sum
        int[] result = new int[n];

        int sum = 0;

        for (int i = 0; i < n; i++) {

            sum += diff[i];

            result[i] = sum;
        }

        return result;
    }
}
```

---

## 5. Dry Run: Step-by-Step Execution

**Input:**

```java
n = 5;

intervals = {
    {0, 1, 9},
    {1, 3, 5},
    {2, 4, 7}
};
```

### Step 1: Initialize Difference Array

```text
diff = [0, 0, 0, 0, 0, 0]
```

We create an array of size `n + 1` because we may need to access `diff[r + 1]`, including when `r = n - 1`.

### Step 2: Apply Range Updates

**Update 1: `[0, 1, 9]`**

```java
diff[0] += 9;
diff[2] -= 9;
```

```text
diff = [9, 0, -9, 0, 0, 0]
```

**Update 2: `[1, 3, 5]`**

```java
diff[1] += 5;
diff[4] -= 5;
```

```text
diff = [9, 5, -9, 0, -5, 0]
```

**Update 3: `[2, 4, 7]`**

```java
diff[2] += 7;
diff[5] -= 7;
```

```text
diff = [9, 5, -2, 0, -5, -7]
```

### Step 3: Calculate Prefix Sum

Now calculate the running sum and store it in the result array.

| Index | diff[i] | Running Sum | result[i] |
| ----- | ------: | ----------: | --------: |
| 0     |       9 |           9 |         9 |
| 1     |       5 |          14 |        14 |
| 2     |      -2 |          12 |        12 |
| 3     |       0 |          12 |        12 |
| 4     |      -5 |           7 |         7 |

**Final Result:**

```java
[9, 14, 12, 12, 7]
```

---

## 6. Understanding the Prefix Sum Connection

The Difference Array stores changes rather than actual values.

The original array can be reconstructed using:

```java
sum += diff[i];
```

Mathematically:

```text
result[i] = diff[0] + diff[1] + ... + diff[i]
```

This is simply a prefix sum.

Remember:

- Difference Array → Efficiently records range updates.
- Prefix Sum → Reconstructs the final values.

Together, they solve range update problems efficiently.

---

## 7. Complexity Analysis

Let:

- `n` = Number of points.
- `m` = Number of interval operations.

| Operation                   | Complexity |
| --------------------------- | ---------- |
| Initialize difference array | O(n)       |
| Process all intervals       | O(m)       |
| Calculate prefix sum        | O(n)       |

**Total Time Complexity:**

```text
O(n + m)
```

**Auxiliary Space Complexity:**

```text
O(n)
```

Note: The expected auxiliary space of O(1) in the problem statement does not account for the output and difference arrays. This implementation uses O(n) auxiliary space for `diff`, plus O(n) for the returned result.

---

## 8. Important DSA Pattern Recognition

Whenever you encounter these problem statements, consider the Difference Array pattern:

| Problem Requirement                              | Possible Approach             |
| ------------------------------------------------ | ----------------------------- |
| Multiple range increment operations              | Difference Array              |
| Range decrement operations                       | Difference Array              |
| Range updates followed by final array            | Difference Array + Prefix Sum |
| Static range sum queries                         | Prefix Sum                    |
| Range updates and range sum queries mixed online | Fenwick Tree / Segment Tree   |
| Dynamic range minimum/maximum queries            | Segment Tree                  |

### Important Template to Remember

For an inclusive range update `[l, r]`:

```java
diff[l] += value;
diff[r + 1] -= value;
```

To reconstruct the array:

```java
int sum = 0;

for (int i = 0; i < n; i++) {

    sum += diff[i];

    result[i] = sum;
}
```

---

## 9. Edge Cases to Remember

**Case 1: Single element update**

```text
n = 5
interval = [2, 2, 10]
```

Output:

```text
[0, 0, 10, 0, 0]
```

**Case 2: Update the entire array**

```text
n = 4
interval = [0, 3, 5]
```

Output:

```text
[5, 5, 5, 5]
```

**Case 3: Multiple overlapping intervals**

```text
n = 4

intervals = {
    {0, 2, 2},
    {1, 3, 3}
}
```

Output:

```text
[2, 5, 5, 3]
```

---

## 10. Revision Notes – Before Moving On

- [ ] Understand why brute force takes O(m \* n).
- [ ] Understand how a Difference Array works.
- [ ] Remember `diff[l] += value`.
- [ ] Remember `diff[r + 1] -= value`.
- [ ] Understand why we allocate `n + 1` elements.
- [ ] Reconstruct the final array using prefix sum.
- [ ] Solve the problem again without looking at the solution.

### Final Takeaway

**Don't update every element in a range when you can record only the beginning and ending changes.**

The Difference Array pattern transforms repeated range updates into efficient O(1) operations per interval, followed by a single O(n) prefix sum pass.

Keep this pattern in your DSA toolkit. It is useful in array manipulation, scheduling, booking systems, frequency counting, and many competitive programming problems.

**Pattern:** Difference Array + Prefix Sum

**Time Complexity:** O(n + m)

**Status:** Concept understood → Practice independently → Revise later.
