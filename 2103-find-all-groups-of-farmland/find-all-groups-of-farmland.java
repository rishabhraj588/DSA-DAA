
import java.util.*;

class Solution {
    public int[][] findFarmland(int[][] land) {

        int m = land.length;
        int n = land[0].length;

        List<int[]> result = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                // Found a new farmland group
                if (land[i][j] == 1) {

                    int r1 = i;
                    int c1 = j;

                    // Find the right boundary
                    int c2 = j;
                    while (c2 < n && land[i][c2] == 1) {
                        c2++;
                    }
                    c2--;

                    // Find the bottom boundary
                    int r2 = i;
                    while (r2 < m && land[r2][j] == 1) {
                        r2++;
                    }
                    r2--;

                    // Store coordinates
                    result.add(new int[]{r1, c1, r2, c2});

                    // Mark the rectangle as visited
                    for (int x = r1; x <= r2; x++) {
                        for (int y = c1; y <= c2; y++) {
                            land[x][y] = 0;
                        }
                    }
                }
            }
        }

        return result.toArray(new int[result.size()][]);
    }
}