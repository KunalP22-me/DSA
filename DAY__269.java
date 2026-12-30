//Problem 1929 Leetcode
class Solution {
    public int[] getConcatenation(int[] nums) {
        int n= nums.length;
        int[] res= new int[2*n];

        int l=0;
        int r=n;

        for(int i=0; i<n; i++){
            res[l]=nums[i];
            res[r]=nums[i];
            l++;
            r++;
        }

        return res;
    }
}
