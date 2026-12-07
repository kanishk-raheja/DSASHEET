class Solution {
    public int longestConsecutive(int[] nums) {
        int n = nums.length;
        HashMap<Integer,Integer> mp = new HashMap<>();
        for(int i=0;i<n;i++)
        {
            mp.put(nums[i],1);
        }
        int longest=0;
        for(int num: mp.keySet())
        {
            if(!mp.containsKey(num-1))
            {
                int length = 1;
                int curr = num;
                while(mp.containsKey(curr+1))
                {
                    curr++;
                    length++;
                }
                longest = Math.max(length,longest);
            }
        }
        return longest;
    }
}
