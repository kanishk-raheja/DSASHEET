class Solution {
    public static int largest(int[] arr) {
        // code here
        int large = Integer.MIN_VALUE;
        int n = arr.length;
        for(int i =0;i<n;i++)
        {
            large = Math.max(arr[i],large);
        }
        return large;
    }
}
