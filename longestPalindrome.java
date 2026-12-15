
class longestPalindrome{
    public String longtPalindrome(String s) {

        String longest = "";
        int maxLength = 0;

        // Generate all possible substrings
        for (int i = 0; i < s.length(); i++) {

            for (int j = i + 1; j <= s.length(); j++) {

                String sub = s.substring(i, j);

                // Check whether substring is palindrome
                boolean isPalindrome = true;

                int left = 0;
                int right = sub.length() - 1;

                while (left < right) {

                    if (sub.charAt(left) != sub.charAt(right)) {
                        isPalindrome = false;
                        break;
                    }

                    left++;
                    right--;
                }

                // Update longest palindrome
                if (isPalindrome && sub.length() > maxLength) {
                    maxLength = sub.length();
                    longest = sub;
                }
            }
        }

        return longest;
    }
}



/* two pointer approach

class Solution {

    public String longestPalindrome(String s) {

        if (s == null || s.length() < 2) {
            return s;
        }

        int start = 0;
        int maxLength = 1;

        for (int i = 0; i < s.length(); i++) {

            // Odd-length palindrome
            int left = i;
            int right = i;

            while (left >= 0 && right < s.length()
                    && s.charAt(left) == s.charAt(right)) {

                if (right - left + 1 > maxLength) {
                    start = left;
                    maxLength = right - left + 1;
                }

                left--;
                right++;
            }

            // Even-length palindrome
            left = i;
            right = i + 1;

            while (left >= 0 && right < s.length()
                    && s.charAt(left) == s.charAt(right)) {

                if (right - left + 1 > maxLength) {
                    start = left;
                    maxLength = right - left + 1;
                }

                left--;
                right++;
            }
        }

        return s.substring(start, start + maxLength);
    }
}
*/ 