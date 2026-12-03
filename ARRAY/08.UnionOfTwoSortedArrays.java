class Solution {
    public static ArrayList<Integer> findUnion(int a[], int b[]) {
        Set<Integer> ans = new TreeSet<>();
        int an = a.length;
        int bn = b.length;
        for(int i=0;i<an;i++)
        {
            ans.add(a[i]);
        }
        for(int i=0;i<bn;i++)
        {
            ans.add(b[i]);
        }
        return new ArrayList<>(ans);
    }
}
