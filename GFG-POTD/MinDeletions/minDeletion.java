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
