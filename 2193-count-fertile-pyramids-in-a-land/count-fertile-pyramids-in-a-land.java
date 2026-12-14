class Solution {
    public int countPyramids(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        if(n == 1 || m ==1){
            return 0;
        }
        int[][] dp = new int[n][m];
        int n2 = dp.length;
        int m2 = dp[0].length;
        int count = 0;
        //fill the arr with -1;
        for(int i =0; i<n;i++){
            Arrays.fill(dp[i],-1);
        }
        //top facong perirmrideds g
        for(int i =n-1;i>=0;i--){
            for(int j = 0; j< m;j++){
                if(grid[i][j] == 1){
                    if(i+1>=n ||j+1>=m||j-1<0){
                        dp[i][j] = 0;
                    }else if(dp[i+1][j]!=-1 && dp[i+1][j-1]!=-1 && dp[i+1][j+1]!=-1){
                        dp[i][j] = Math.min(dp[i+1][j],Math.min(dp[i+1][j-1],dp[i+1][j+1]))+1;
                    }else{
                        dp[i][j] = 0;
                    }
                }
                if(dp[i][j]>=1){
                    count += dp[i][j];
                }
            }
        }
        //filling arrays wtih -1
         for(int i =0; i<n;i++){
            Arrays.fill(dp[i],-1);
        }
        //bottom faceing primides 
        for(int i =0; i<n;i++){
            for(int j =0;j<m;j++){
                if(grid[i][j]==1){
                    if(i-1<0 || j+1>=m||j-1<0){
                        dp[i][j] =0;
                    }else if(dp[i-1][j]!=-1&& dp[i-1][j+1]!=-1&& dp[i-1][j-1]!=-1){
                        dp[i][j] = Math.min(dp[i-1][j],Math.min(dp[i-1][j+1],dp[i-1][j-1]))+1;
                    }else{
                        dp[i][j] =0;
                    }
                }
                if(dp[i][j]>=1){
                   count += dp[i][j];
                }
            }
        }
        return count;
    }
}