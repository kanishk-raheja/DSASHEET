class Solution {
    public int getSecondLargest(int[] arr) {
        int n = arr.length;
        int largest = Integer.MIN_VALUE;
        int secLargest=Integer.MIN_VALUE;
        for(int i =0;i<n;i++)
        {
            if(arr[i]>largest)
            {
                secLargest= largest;
                largest= arr[i];
            }
            else if(arr[i]>secLargest && largest != arr[i])
            {
                secLargest = arr[i];
            }
        }
        return (secLargest==Integer.MIN_VALUE)? -1 : secLargest;
    }
}
