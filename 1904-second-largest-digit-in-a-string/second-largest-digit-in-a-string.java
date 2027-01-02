class Solution {
    public int secondHighest(String s) {
        int large = -1;
        int second_large = -1;

        for (int i = 0; i < s.length(); i++) {
            int digit = s.charAt(i) - '0';

            if (digit >= 0 && digit <= 9) {
                if (digit > large) {
                    second_large = large;
                    large = digit;
                } 
                else if (digit < large && digit > second_large) {
                    second_large = digit;
                }
            }
        }

        return second_large;
    }
}