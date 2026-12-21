
class Solution {
    public int longCommSubstr(String s1, String s2) {

        // STEP 1: Calculate the length of both strings.
        int m = s1.length();
        int n = s2.length();

        // STEP 2: Create a 1D DP array of size n + 1.
        //
        // dp[j] represents the length of the longest common
        // suffix ending at the current character of s1
        // and the character at index j-1 of s2.
        //
        // We use n + 1 because DP indexing starts from 1,
        // while Java string indexing starts from 0.
        //
        // Initially, every value is 0 because no characters
        // have been matched yet.
        int[] dp = new int[n + 1];

        // STEP 3: Store the maximum common substring length.
        //
        // We update this variable whenever we find a longer
        // common substring during the DP traversal.
        int ans = 0;

        // STEP 4: Traverse the first string character by character.
        //
        // i starts from 1 because our DP uses 1-based indexing.
        for (int i = 1; i <= m; i++) {

            // STEP 5: Traverse the second string BACKWARDS.
            //
            // Why backwards?
            // Our recurrence is:
            // dp[j] = dp[j - 1] + 1
            //
            // We need dp[j - 1] from the PREVIOUS row.
            // If we traverse forwards, dp[j - 1] may already
            // have been updated in the current row.
            //
            // Backward traversal preserves the previous row's
            // diagonal value until we use it.
            for (int j = n; j >= 1; j--) {

                // STEP 6: Compare the current characters
                // of both strings.
                //
                // i - 1 and j - 1 are used because Java strings
                // are 0-indexed, but our DP array uses 1-based indexing.
                if (s1.charAt(i - 1) == s2.charAt(j - 1)) {

                    // CASE 1: CHARACTERS MATCH
                    //
                    // If both characters are equal, we can extend
                    // the previous common substring by 1.
                    //
                    // dp[j - 1] contains the previous diagonal value.
                    //
                    // Example:
                    // Previous matching substring = "b" (length 1)
                    // Current matching character = 'c'
                    // New substring = "bc" (length 2)
                    dp[j] = dp[j - 1] + 1;

                    // STEP 7: Update the maximum answer.
                    //
                    // We use Math.max() because the longest
                    // common substring can end at any position.
                    //
                    // We don't necessarily find it at the end
                    // of both strings.
                    ans = Math.max(ans, dp[j]);

                } else {

                    // CASE 2: CHARACTERS DO NOT MATCH
                    //
                    // A substring must contain continuous characters.
                    //
                    // If characters don't match, the current
                    // common substring breaks.
                    //
                    // Therefore, we reset dp[j] to 0.
                    //
                    // IMPORTANT:
                    // We use 0 instead of Math.max() because
                    // we cannot continue a substring after a mismatch.
                    dp[j] = 0;
                }
            }
        }

        // STEP 8: Return the maximum length found.
        //
        // If no common character exists, ans remains 0.
        return ans;
    }
}

/*
=========================================================
DRY RUN:
=========================================================

s1 = "acbc"
s2 = "abc"

Initial DP:
dp = [0, 0, 0, 0]
ans = 0

1. Compare 'a' with 'a':
   Characters match.
   dp[1] = 0 + 1 = 1
   ans = 1

2. Compare 'c' with 'b':
   Characters don't match.
   dp[2] = 0

3. Compare 'b' with 'b':
   Characters match.
   dp[2] = 0 + 1 = 1

4. Compare 'c' with 'c':
   Characters match.
   dp[3] = 1 + 1 = 2
   ans = 2

Longest Common Substring = "bc"

OUTPUT = 2

=========================================================
COMPLEXITY ANALYSIS:
=========================================================

Let:
m = s1.length()
n = s2.length()

TIME COMPLEXITY:
O(m * n)

Reason:
We traverse both strings using nested loops.

AUXILIARY SPACE:
O(n)

Reason:
We maintain only one DP array of size n + 1,
instead of creating a complete 2D DP matrix.

=========================================================
IMPORTANT DP REVISION:
=========================================================

LONGEST COMMON SUBSTRING:
On mismatch -> dp[j] = 0

LONGEST COMMON SUBSEQUENCE:
On mismatch -> Math.max(top, left)

KEY OPTIMIZATION:
Traverse the inner loop backwards to preserve
the previous row's diagonal DP value.

=========================================================
*/
