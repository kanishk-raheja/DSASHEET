class Solution {
    static ArrayList<Integer> leaders(int arr[]) {
        int n = arr.length;
        ArrayList<Integer> ans= new ArrayList<>();
        int element = arr[n-1];
        ans.add(element);
        for(int i=n-2;i>=0;i--)
        {
            if(arr[i]>=element)
            {
                element=arr[i];
                ans.add(element);
            }
        }
        Collections.reverse(ans);
        return ans;
    }
}
