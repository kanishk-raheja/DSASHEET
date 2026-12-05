class Solution {
    public int maxSubArray(int[] nums) {
        int n = nums.length;
        int maxi = Integer.MIN_VALUE;
        int sum=0;
        for(int i=0;i<n;i++)
        {
            sum+=nums[i];
            maxi=Math.max(maxi,sum);
            sum = Math.max(sum,0);
        }
        return maxi;
    }
}
