class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int n = nums.length;
        HashMap<Integer,Integer> mp= new HashMap<>();
        ArrayList<Integer> ans = new ArrayList<>();
        for(int i=0;i<n;i++)
        {
            mp.put(nums[i],mp.getOrDefault(nums[i],0)+1);
        }
        for(int temp:mp.keySet())
        {
            if(mp.get(temp)>n/3)
            {
                ans.add(temp);
            }
        }
        return ans;
    }
}
