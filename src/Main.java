import strings.LongestPalindrome;
import strings.Palindrome;

/**
 * Main driver class to demonstrate DSA problem solutions.
 */
public class Main {
    public static void main(String[] args) {
        // --- Palindrome Check ---
        Palindrome palindrome = new Palindrome();
        System.out.println("=== Palindrome Check ===");
        System.out.println("'racecar' -> " + palindrome.checkPalindrome("racecar"));  // true
        System.out.println("'hello'   -> " + palindrome.checkPalindrome("hello"));    // false
        System.out.println("'aabaa'   -> " + palindrome.checkPalindrome("aabaa"));    // true
        System.out.println();

        // --- Longest Palindromic Substring ---
        LongestPalindrome longestPalindrome = new LongestPalindrome();
        System.out.println("=== Longest Palindromic Substring ===");
        System.out.println("'aabaa'   -> " + longestPalindrome.checkLongestPalindrome("aabaa"));    // aabaa
        System.out.println("'aaabaaa' -> " + longestPalindrome.checkLongestPalindrome("aaabaaa"));  // aaabaaa
        System.out.println("'abcbd'   -> " + longestPalindrome.checkLongestPalindrome("abcbd"));    // bcb
    }
}
