class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int l=0,r=0,n=nums.length;
        int sum=0;
        int len=Integer.MAX_VALUE;

        while(r<n){
            sum+=nums[r];
            r++;

            while(sum>=target){
                len = Math.min(len,r-l);
                sum-=nums[l];
                l++;
            }
        }

        return len == Integer.MAX_VALUE? 0:len;
    }
}