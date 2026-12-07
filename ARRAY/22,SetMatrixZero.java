class Solution {
    public void setZeroes(int[][] matrix) {
        HashMap<Pair<Integer,Integer>,Integer> mp = new HashMap<>();
        int n=matrix.length;
        int m=matrix[0].length;
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<m;j++)
            {
                if(matrix[i][j]==0)
                {
                    mp.put(new Pair<>(i,j),1);
                }
            }
        }
        for(Pair<Integer,Integer> p: mp.keySet())
        {
            int row = p.getKey();
            int col = p.getValue();
            for(int i =0;i<n;i++)
            {
                matrix[i][col]=0;
            }
            for(int j =0;j<m;j++)
            {
                matrix[row][j]=0;
            }
        }

    }
}
