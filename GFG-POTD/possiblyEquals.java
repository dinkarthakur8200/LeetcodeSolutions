
class Solution {

    // OFFSET is used to handle negative and positive difference values.
    //
    // Our difference can be negative or positive.
    // But array indexes cannot be negative.
    //
    // So we add OFFSET to the difference to convert it
    // into a valid positive array index.
    //
    // Example:
    // difference = -2 -> index = 997
    // difference = 0 -> index = 999
    // difference = 2 -> index = 1001
    //
    // The constraints allow us to keep the difference
    // within this allocated range.
    private static final int OFFSET = 999;

    public boolean possiblyEquals(String s1, String s2) {

        // STEP 1: CREATE A 3D VISITED ARRAY.
        //
        // visited[i][j][difference + OFFSET]
        //
        // It represents whether a particular DFS state
        // has already been explored.
        //
        // Dimension 1: Current index in s1.
        // Dimension 2: Current index in s2.
        // Dimension 3: Current difference between represented
        // characters of s1 and s2.
        //
        // We add 1 to both string lengths because indexes
        // can reach the end of the strings.
        //
        // The third dimension has 2 * OFFSET + 1 positions
        // to accommodate negative, zero and positive differences.
        boolean[][][] visited = new boolean[s1.length() + 1][s2.length() + 1][2 * OFFSET + 1];

        // STEP 2: START DFS.
        //
        // Initially:
        // i = 0 -> Start of s1.
        // j = 0 -> Start of s2.
        // difference = 0 -> No unmatched characters.
        //
        // We pass the same visited array to every recursive call
        // so previously explored states can be reused.
        return match(s1, s2, 0, 0, 0, visited);
    }

    private boolean match(
            String first,
            String second,
            int i,
            int j,
            int difference,
            boolean[][][] visited) {

        // STEP 3: BASE CASE.
        //
        // If both strings are completely processed,
        // we have found a valid match only if the difference
        // between their represented lengths is zero.
        //
        // difference == 0 means both strings represent
        // exactly the same number of original characters.
        if (i == first.length() && j == second.length()) {
            return difference == 0;
        }

        // STEP 4: CHECK WHETHER THIS STATE WAS ALREADY VISITED.
        //
        // The current state consists of:
        // i, j and difference.
        //
        // OFFSET converts a negative difference into
        // a valid array index.
        //
        // IMPORTANT:
        // This implementation stores only failed states.
        // If a state was visited and later returned true,
        // execution would already have stopped.
        if (visited[i][j][difference + OFFSET]) {
            return false;
        }

        // Mark this state as visited before exploring
        // its possible transitions.
        visited[i][j][difference + OFFSET] = true;

        // STEP 5: PROCESS DIGITS IN THE FIRST STRING.
        //
        // We process digits in first only when:
        //
        // difference <= 0
        //
        // Why?
        // If difference > 0, first already has extra
        // unmatched characters.
        // We should consume characters from second first.
        //
        // If difference <= 0, we can explore numeric
        // interpretations from first to balance the difference.
        //
        // Also check that i is inside the string
        // and the current character is a digit.
        if (difference <= 0 &&
                i < first.length() &&
                digit(first.charAt(i))) {

            // count stores the number represented
            // by the consecutive digits we are processing.
            int count = 0;

            // Explore every possible consecutive digit prefix.
            //
            // Example:
            // If the current digits are "123",
            // we explore:
            // "1" -> count = 1
            // "12" -> count = 12
            // "123" -> count = 123
            //
            // We do not need to stop after 3 digits explicitly
            // because the problem guarantees at most 3 consecutive digits.
            for (int end = i; end < first.length() && digit(first.charAt(end)); end++) {

                // Convert the current digit sequence into an integer.
                //
                // Example:
                // count = 1
                // count = 1 * 10 + 2 = 12
                // count = 12 * 10 + 3 = 123
                count = 10 * count + first.charAt(end) - '0';

                // Explore this possible interpretation.
                //
                // end + 1 -> Move past the digits we have consumed.
                // j -> Second string remains at the same position.
                // difference + count
                // -> First string represents additional
                // unknown characters.
                //
                // If any possible interpretation succeeds,
                // immediately return true.
                if (match(
                        first,
                        second,
                        end + 1,
                        j,
                        difference + count,
                        visited)) {
                    return true;
                }
            }
        }

        // STEP 6: PROCESS DIGITS IN THE SECOND STRING.
        //
        // We process digits in second only when:
        //
        // difference >= 0
        //
        // If difference < 0, second already has extra
        // unmatched characters.
        //
        // So we should consume characters from first instead.
        //
        // If difference >= 0, we can explore numeric
        // interpretations from second.
        if (difference >= 0 &&
                j < second.length() &&
                digit(second.charAt(j))) {

            // Stores the number represented by consecutive digits.
            int count = 0;

            // Explore every possible consecutive digit prefix.
            //
            // Example:
            // "44" can be interpreted as:
            // 4
            // 44
            for (int end = j; end < second.length() && digit(second.charAt(end)); end++) {

                // Build the number digit by digit.
                count = 10 * count + second.charAt(end) - '0';

                // Explore this interpretation.
                //
                // end + 1 -> Move past the digits consumed in second.
                // i -> First string remains at its current position.
                //
                // difference - count
                // -> Second string represents additional
                // unknown characters.
                if (match(
                        first,
                        second,
                        i,
                        end + 1,
                        difference - count,
                        visited)) {
                    return true;
                }
            }
        }

        // STEP 7: HANDLE EXTRA CHARACTERS IN THE SECOND STRING.
        //
        // If difference < 0:
        //
        // Second string represents more unmatched characters
        // than the first string.
        //
        // Therefore, consume one actual letter from first
        // to balance one of those unmatched characters.
        //
        // Example:
        // difference = -2
        // After consuming one character from first:
        // difference = -2 + 1 = -1
        if (difference < 0 &&
                i < first.length() &&
                !digit(first.charAt(i))) {

            // Move forward in first by one character.
            // Increase difference by 1 because one extra
            // character from second has now been accounted for.
            return match(
                    first,
                    second,
                    i + 1,
                    j,
                    difference + 1,
                    visited);
        }

        // STEP 8: HANDLE EXTRA CHARACTERS IN THE FIRST STRING.
        //
        // If difference > 0:
        //
        // First string represents more unmatched characters
        // than the second string.
        //
        // Therefore, consume one actual letter from second
        // to balance one of those unmatched characters.
        //
        // Example:
        // difference = 2
        // After consuming one character from second:
        // difference = 2 - 1 = 1
        if (difference > 0 &&
                j < second.length() &&
                !digit(second.charAt(j))) {

            // Move forward in second by one character.
            // Decrease difference by 1.
            return match(
                    first,
                    second,
                    i,
                    j + 1,
                    difference - 1,
                    visited);
        }

        // STEP 9: WHEN DIFFERENCE IS ZERO, COMPARE LETTERS.
        //
        // If difference == 0:
        //
        // Both strings are aligned.
        // Neither string has extra unmatched characters.
        //
        // Therefore, their current characters must match.
        //
        // Conditions:
        // 1. Both indexes must be within their strings.
        // 2. Both current characters must be letters.
        // 3. Both letters must be equal.
        //
        // If all conditions are satisfied,
        // consume one character from each string
        // and continue DFS.
        return difference == 0 &&
                i < first.length() &&
                j < second.length() &&
                !digit(first.charAt(i)) &&
                first.charAt(i) == second.charAt(j) &&
                match(
                        first,
                        second,
                        i + 1,
                        j + 1,
                        0,
                        visited);
    }

    // STEP 10: CHECK WHETHER A CHARACTER IS A DIGIT.
    //
    // We check the ASCII range of digits:
    // '0' through '9'.
    //
    // If the character falls within this range,
    // return true; otherwise, return false.
    private boolean digit(char value) {
        return value >= '0' && value <= '9';
    }
}
