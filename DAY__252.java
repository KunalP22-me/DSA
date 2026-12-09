//Problem 2301 Leetcode
class Solution {
    public boolean matchReplacement(String s, String sub, char[][] map) {
        int n1 = sub.length();
        int n2 = s.length();

        boolean[][] allowed = new boolean[128][128];

        for (int i = 0; i < map.length; i++) {
            allowed[map[i][0]][map[i][1]] = true;
        }

        int l = 0;
        int r = n1 - 1;

        while (r < n2) {
            boolean valid = true;

            for (int i = 0; i < n1; i++) {
                char c = sub.charAt(i);
                char ch = s.charAt(l + i);

                if (c == ch) continue;

                if (!allowed[c][ch]) {
                    valid = false;
                    break;
                }
            }

            if (valid) return true;

            l++;
            r++;
        }

        return false;
    }
}
