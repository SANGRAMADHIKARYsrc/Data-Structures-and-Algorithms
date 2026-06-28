//solved by sangram
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

class Solution {
    private int[][] directions = {{0,1},{0,-1},{1,0},{-1,0}};
    private int rows, cols;

    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        rows = heights.length;
        cols = heights[0].length;
        Set<String> pacific = new HashSet<>();
        Set<String> atlantic = new HashSet<>();

        for (int r = 0; r < rows; r++) {
            dfs(heights, r, 0, pacific, heights[r][0]);
            dfs(heights, r, cols - 1, atlantic, heights[r][cols - 1]);
        }
        for (int c = 0; c < cols; c++) {
            dfs(heights, 0, c, pacific, heights[0][c]);
            dfs(heights, rows - 1, c, atlantic, heights[rows - 1][c]);
        }

        List<List<Integer>> result = new ArrayList<>();
        for (String cell : pacific) {
            if (atlantic.contains(cell)) {
                String[] parts = cell.split(",");
                List<Integer> coord = new ArrayList<>();
                coord.add(Integer.parseInt(parts[0]));
                coord.add(Integer.parseInt(parts[1]));
                result.add(coord);
            }
        }
        return result;
    }

    private void dfs(int[][] heights, int r, int c, Set<String> visited, int prevHeight) {
        String key = r + "," + c;
        if (r < 0 || r >= rows || c < 0 || c >= cols || visited.contains(key) || heights[r][c] < prevHeight) return;
        visited.add(key);
        for (int[] d : directions) {
            dfs(heights, r + d[0], c + d[1], visited, heights[r][c]);
        }
    }
}
