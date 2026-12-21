class Solution {
    Boolean[][][] dp;
    public boolean possiblyEquals(String s1, String s2) {
        dp = new Boolean[s1.length() + 1]
                        [s2.length() + 1][2001];

        return solve(0, 0, 0, s1, s2);
    }
    public boolean solve(int i, int j, int diff,
                         String s1, String s2) {

        if (i == s1.length() && j == s2.length()) {
            return diff == 0;
        }

        int offset = 1000;

        if (dp[i][j][diff + offset] != null) {
            return dp[i][j][diff + offset];
        }

        boolean ans = false;

        
        int num = 0;

        for (int k = i; k < s1.length() &&
             Character.isDigit(s1.charAt(k)); k++) {

            num = num * 10 + (s1.charAt(k) - '0');

            if (solve(k + 1, j, diff + num, s1, s2)) {
                ans = true;
                break;
            }
        }

        
        num = 0;

        for (int k = j; !ans && k < s2.length() &&
             Character.isDigit(s2.charAt(k)); k++) {

            num = num * 10 + (s2.charAt(k) - '0');

            if (solve(i, k + 1, diff - num, s1, s2)) {
                ans = true;
                break;
            }
        }

       
        if (!ans && diff == 0 &&
            i < s1.length() && j < s2.length() &&
            Character.isLetter(s1.charAt(i)) &&
            Character.isLetter(s2.charAt(j))) {

            if (s1.charAt(i) == s2.charAt(j)) {
                ans = solve(i + 1, j + 1, 0, s1, s2);
            }
        }

       
        if (!ans && diff > 0 && j < s2.length() &&
            Character.isLetter(s2.charAt(j))) {

            ans = solve(i, j + 1, diff - 1, s1, s2);
        }

        
        if (!ans && diff < 0 && i < s1.length() &&
            Character.isLetter(s1.charAt(i))) {

            ans = solve(i + 1, j, diff + 1, s1, s2);
        }

        dp[i][j][diff + offset] = ans;

        return ans;
    }
}
