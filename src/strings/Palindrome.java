package strings;

/**
 * Problem: Check if a String is a Palindrome
 *
 * Given a string, determine whether it reads the same forwards and backwards.
 *
 * Example:
 *   Input:  "racecar"
 *   Output: true
 *
 *   Input:  "hello"
 *   Output: false
 *
 * Approach:
 *   - Reverse the string by iterating from the last character to the first.
 *   - Compare the reversed string with the original.
 *   - If they are equal, the string is a palindrome.
 *
 * Time Complexity:  O(n) — where n is the length of the string (single pass to reverse + O(n) for equals).
 * Space Complexity: O(n) — for storing the reversed string.
 *
 * Note: This can be optimized to O(1) space by using a two-pointer approach
 * comparing characters from both ends toward the center.
 */
public class Palindrome {

    public boolean checkPalindrome(String str) {
        String strReverse = "";
        for (int i = str.length() - 1; i >= 0; i--) {
            strReverse = strReverse + str.charAt(i);
        }
        return str.equals(strReverse);
    }
}
