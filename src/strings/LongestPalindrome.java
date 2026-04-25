package strings;

/**
 * Problem: Longest Palindromic Substring
 *
 * Given a string, find the longest substring which is a palindrome.
 *
 * Example:
 *   Input:  "aabaa"
 *   Output: "aabaa"
 *
 *   Input:  "aaabaaa"
 *   Output: "aaabaaa"
 *
 *   Input:  "abcbd"
 *   Output: "bcb"
 *
 * Approach (Brute Force):
 *   - Generate all possible substrings using two nested loops.
 *   - For each substring, check if it is a palindrome using a two-pointer technique.
 *   - Track the longest palindromic substring found.
 *
 * Time Complexity:  O(n^3) — O(n^2) substrings, each checked in O(n) time.
 * Space Complexity: O(n)   — for storing the current substring and result.
 *
 * Optimization Opportunities:
 *   - Expand Around Center: O(n^2) time, O(1) space — expand from each character (and each pair)
 *     outward while characters match.
 *   - Manacher's Algorithm: O(n) time, O(n) space — the optimal solution using symmetry properties.
 */
public class LongestPalindrome {

    /**
     * Finds the longest palindromic substring in the given string.
     *
     * @param str the input string
     * @return the longest palindromic substring
     */
    public String checkLongestPalindrome(String str) {
        int max = 0;
        String result = "";

        for (int i = 0; i < str.length(); i++) {
            for (int j = i + 1; j <= str.length(); j++) {
                String currentString = str.substring(i, j);
                if (checkPalindrome(str.toCharArray(), i, j - 1)) {
                    if (currentString.length() > max) {
                        max = currentString.length();
                        result = currentString;
                    }
                }
            }
        }

        return result;
    }

    /**
     * Checks if a portion of a character array is a palindrome using two pointers.
     *
     * @param str the character array
     * @param s   start index (inclusive)
     * @param e   end index (inclusive)
     * @return true if the substring is a palindrome
     *
     * Time Complexity:  O(n) — single pass with two pointers.
     * Space Complexity: O(1) — no extra space used.
     */
    public boolean checkPalindrome(char[] str, int s, int e) {
        int p1 = s;
        int p2 = e;
        while (p1 < p2) {
            if (str[p1] == str[p2]) {
                p1++;
                p2--;
            } else {
                return false;
            }
        }
        return true;
    }
}
