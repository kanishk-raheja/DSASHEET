class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        int i = 0;
        int n = nums.length;
        List<List<Integer>> ans= new ArrayList<>();
        Arrays.sort(nums);
        while(i<n)
        {
            if(i>0 && nums[i]==nums[i-1])
            {
                i++;
                continue;
            }
            int j = i+1;
            int k = n-1;
            while(j<k)
            {
                int sum = nums[i]+nums[j]+nums[k];
                if(sum>0)
                {
                    k--;
                }
                else if(sum<0)
                {
                    j++;
                }
                else
                {
                    List<Integer> temp = new ArrayList<>();
                    temp.add(nums[k]);
                    temp.add(nums[j]);
                    temp.add(nums[i]);
                    j++;
                    k--;
                    while(j<k && nums[j]==nums[j-1])j++;
                    while(j<k && nums[k]==nums[k+1])k--;
                    ans.add(temp);
                }
            }
            i++;
        }
        return ans;
    }
}
