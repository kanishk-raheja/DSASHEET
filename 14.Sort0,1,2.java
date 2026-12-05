class Solution {
    public void swap(int[] nums,int i,int j)
    {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j]=temp; 
    }
    public void sortColors(int[] nums) {
        int low =0,mid =0,n =nums.length,high = n-1;
        while(mid<=high)
        {
            if(nums[mid]==0)
            {
                swap(nums,mid,low);
                low++;
                mid++;
            }
            else if(nums[mid]==2)
            {
                swap(nums,high,mid);
                high--;
            }
            else
            {
                mid++;
            }
        }
    }
}
