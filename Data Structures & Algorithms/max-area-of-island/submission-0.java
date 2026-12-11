class Solution {
    public int maxAreaOfIsland(int[][] grid) {

        int rows = grid.length;
        int cols = grid[0].length;
        int maxArea = 0;

        for(int r = 0; r < rows; r++){
            for(int c = 0; c < cols; c++){
                if(grid[r][c] == 1){
                    int temp = dfs(grid, r, c, rows, cols);
                    if(temp > maxArea){
                        maxArea = temp;
                    }
                }
            }
        }

        return maxArea;
        
    }

    private int dfs(int[][] grid, int r, int c, int rows, int cols){
        if(r < 0 || c < 0 || r >= rows || c >= cols || grid[r][c] == 0){
            return 0;
        }

        grid[r][c] = 0;

        int area = 1;
        area += dfs(grid, r+1, c, rows, cols);
        area += dfs(grid, r-1, c, rows, cols);
        area += dfs(grid, r, c+1, rows, cols);
        area += dfs(grid, r, c-1, rows, cols);

        return area;
    }
}
