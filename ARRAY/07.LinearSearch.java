class Solution {
    public int binarySearch(int[] arr, int k) {
        // code here
        int n = arr.length;
        int index = -1;
        for(int i=0;i<n;i++)
        {
            if(arr[i]==k)
            {
                index = i;
            }
        }
        return index;
    }
}
