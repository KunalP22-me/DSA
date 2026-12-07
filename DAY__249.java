//Problem 2086 Leetcode
class Solution {
    public int minimumBuckets(String h) {
        int n = h.length();

        char[] arr = h.toCharArray();
        int ct = 0;

        for(int i = 0; i < n; i++) {
            if(arr[i] == 'H') {
                
                if(i > 0 && arr[i-1] == 'B') {
                    continue;
                }

                if(i+1 < n && arr[i+1] == '.') { //Right
                    arr[i+1] = 'B';
                    ct++;
                }

                else if(i > 0 && arr[i-1] == '.') { //Left
                    arr[i-1] = 'B';
                    ct++;
                }

                else {
                    return -1;
                }
            }
        }
        return ct;
    }
}
