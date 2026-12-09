class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals,(a,b)->Integer.compare(a[0],b[0]));
        int n = intervals.length;
        List<int[]> ans = new ArrayList<>();
        for(int i=0;i<n;i++)
        {
            int start=intervals[i][0];
            int end = intervals[i][1];
            if(ans.size()==0 || start > ans.get(ans.size()-1)[1])
            {
                int[] temp ={start,end};
                ans.add(temp);
            }
            else
            {
                int[] last = ans.get(ans.size()-1);
                last[1]=Math.max(last[1],end); 
            }
        }
        return ans.toArray(new int[ans.size()][]);

    }
}
