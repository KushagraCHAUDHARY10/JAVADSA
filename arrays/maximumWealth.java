1672. Richest Customer Wealth

class Solution {
    public int maximumWealth(int[][] accounts) {
        int row = accounts.length;
        int col = accounts[0].length;
        int maxWealth = 0;
        for(int i=0; i<row; i++){
            int wealth = 0;
            for(int j=0; j<col; j++){
                wealth+=accounts[i][j];
            }
            if(wealth>maxWealth)
                maxWealth = wealth;
        }
        return maxWealth;
    }
}