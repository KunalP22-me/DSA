//Problem 1470 Leetcode
class Solution {
    public int[] shuffle(int[] nums, int n) {

        int[]  res= new int[2*n];

        int l=0;
        int r=1;

        for(int i=0; i<n; i++){
            res[l]=nums[i];
            res[r]=nums[i+n];
            l=l+2;
            r=r+2;
        }

        return res;
        
    }
}
