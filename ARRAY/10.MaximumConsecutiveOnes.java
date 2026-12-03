class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int n = nums.length;
        int maxi=0,sum=0;
        for(int i=0;i<n;i++)
        {
            if(nums[i]==0)
            {
                sum = 0;
                continue;
            }
            else
            {
                sum+=nums[i];
                maxi = Math.max(sum,maxi);
            }
        }
        return maxi;
    }
}
