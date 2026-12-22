# LeetCode 3545 — Minimum Deletions for At Most K Distinct Characters

- **Platform:** LeetCode
- **Problem Number:** 3545
- **Difficulty:** Easy
- **Topics:** Greedy, Frequency Counting, Sorting, String

## Problem Statement

Given a string `s` consisting of lowercase English letters and an integer `k`, delete some characters (possibly none) so that the resulting string contains at most `k` distinct characters.

Return the minimum number of deletions required.

## Approach: Greedy + Frequency Counting

### Intuition

The key observation is that if the number of distinct characters exceeds `k`, we must completely remove all occurrences of some characters.

To minimize the number of deletions, we should always remove the characters with the smallest frequencies first.

For example:

```text
s = "yyyzz"
k = 1

Character Frequencies:
y = 3
z = 2

Sorted Frequencies:
[2, 3]

Distinct Characters = 2
Allowed Distinct Characters = 1

Characters to Remove = 2 - 1 = 1

Minimum Deletions = 2
```

We remove `'z'` because it has the smallest frequency.

Result: `"yyy"`

Answer: `2`

## Algorithm

1. Create an integer array of size 26 to store the frequency of each lowercase character.
2. Traverse the string and calculate the frequency of every character.
3. Store the frequencies of characters that actually appear in the string.
4. Calculate the total number of distinct characters.
5. If the distinct character count is already less than or equal to `k`, return `0`.
6. Sort the frequencies in ascending order.
7. Calculate the number of characters that must be completely removed: `distinct - k`.
8. Add the smallest frequencies to calculate the minimum deletions.
9. Return the final answer.

## Java Solution

```java
import java.util.*;

class Solution {
    public int minDeletion(String s, int k) {

        // Step 1: Count character frequencies
        int[] freq = new int[26];

        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            freq[ch - 'a']++;
        }

        // Step 2: Store frequencies of present characters
        List<Integer> frequencies = new ArrayList<>();

        for (int f : freq) {

            if (f > 0) {
                frequencies.add(f);
            }
        }

        // Step 3: Count distinct characters
        int distinct = frequencies.size();

        // If distinct characters are already <= k
        if (distinct <= k) {
            return 0;
        }

        // Step 4: Sort frequencies in ascending order
        Collections.sort(frequencies);

        // Step 5: Calculate required deletions
        int remove = distinct - k;

        int deletions = 0;

        // Remove characters having smallest frequencies
        for (int i = 0; i < remove; i++) {

            deletions += frequencies.get(i);
        }

        return deletions;
    }
}
```

## Dry Run

**Input:**

```text
s = "aaabbbccdd"
k = 2
```

### Step 1: Frequency Counting

| Character | Frequency |
| --------- | --------: |
| a         |         3 |
| b         |         3 |
| c         |         2 |
| d         |         2 |

### Step 2: Sort Frequencies

```text
[2, 2, 3, 3]
```

### Step 3: Calculate Characters to Remove

```text
distinct = 4
k = 2

remove = distinct - k
remove = 4 - 2 = 2
```

### Step 4: Calculate Minimum Deletions

Remove the two smallest frequencies:

```text
deletions = 2 + 2

deletions = 4
```

**Output:**

```text
4
```

## Complexity Analysis

Let:

- `n` = Length of the input string.
- `d` = Number of distinct characters.

| Operation              | Complexity |
| ---------------------- | ---------- |
| Frequency Counting     | O(n)       |
| Collecting Frequencies | O(26)      |
| Sorting Frequencies    | O(d log d) |
| Calculating Deletions  | O(d)       |

**Time Complexity:**

`O(n + d log d)`

Since there are only 26 possible lowercase English characters, `d` is bounded by 26. Therefore, the overall time complexity is effectively O(n).

**Auxiliary Space Complexity:**

`O(1)`

The frequency array and frequency list have a fixed maximum size of 26.

## Key Learnings

- Frequency counting using an array of size 26.
- Greedy algorithm and decision-making.
- Sorting frequencies to minimize deletion cost.
- Removing entire character groups instead of individual characters.
- Optimizing string problems using frequency-based techniques.

## Pattern Recognition

**Greedy + Frequency Counting + Sorting**

Whenever a problem asks you to minimize deletions while reducing the number of distinct elements, consider removing the least frequent elements first.

---

**Status:** Solved ✓

**Keep Learning. Keep Building. Keep Growing.**
