
class Solution {
    public int[] pointCounts(int n, int[][] intervals) {

        // Step 1: Create difference array
        int[] diff = new int[n + 1];

        // Step 2: Process all interval updates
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
