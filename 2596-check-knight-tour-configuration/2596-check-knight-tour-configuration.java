class Solution {
    int ct = 0;
    public boolean helper(int[][] grid,int i,int j,int val){
        int n = grid.length;
        ct++;
        // base case
        if(grid[i][j] == n*n - 1 && ct == n*n){
            return true;
        }

        // up
        int row = i - 2;
        int col = j + 1;
        if(row >= 0 && col <= n - 1){
            if(grid[row][col] == val + 1){
                return helper(grid,row,col,val + 1);
            }
        }
        col = col - 2;
        if(row >= 0 && col >= 0){
            if(grid[row][col] == val + 1){
                return helper(grid,row,col,val + 1);
            }
        }

        // right
        row = i - 1;
        col = j + 2;
        if(row >= 0 && col <= n - 1){
            if(grid[row][col] == val + 1){
                return helper(grid,row,col,val + 1);
            }
        }
        row = row + 2;
        if(row <= n-1 && col <= n - 1){
            if(grid[row][col] == val + 1){
                return helper(grid,row,col,val + 1);
            }
        }
        // down
        row = i + 2;
        col = j + 1;
        if(row <= n-1 && col <= n - 1){
            if(grid[row][col] == val + 1){
                return helper(grid,row,col,val + 1);
            }
        }
        col = col - 2;
        if(row <= n-1 && col >= 0){
            if(grid[row][col] == val + 1){
                return helper(grid,row,col,val + 1);
            }
        }
        // left
        row = i - 1;
        col = j - 2;
        if(row >= 0 && col >=0){
            if(grid[row][col] == val + 1){
                return helper(grid,row,col,val + 1);
            }
        }
        row = row + 2;
        if(row <= n-1 && col >= 0){
            if(grid[row][col] == val + 1){
                return helper(grid,row,col,val + 1);
            }
        }

        return false;
    }
    public boolean checkValidGrid(int[][] grid) {
        if(grid[0][0] != 0){
            return false;
        }
        return helper(grid,0,0,0);
    }
}