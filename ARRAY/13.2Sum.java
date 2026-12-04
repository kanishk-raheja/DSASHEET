class Solution {
    public int[] twoSum(int[] nums, int target) {
        int n = nums.length;
        HashMap<Integer,Integer> mp = new HashMap<>();
        for(int i=0;i<n;i++)
        {
            int temp = target-nums[i];
            if(mp.get(temp)!=null)
            {
                return new int[]{i,mp.get(temp)};
            }
            mp.put(nums[i],i);
        }
        return new int[]{};
    }
}
