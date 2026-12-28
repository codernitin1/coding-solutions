import java.util.ArrayList;

class Solution {
    static int[] rows = {-2, -1, 1, 2, 2, 1, -1, -2};
    static int[] cols = {1, 2, 2, 1, -1, -2, -2, -1};

    public ArrayList<ArrayList<Integer>> knightTour(int n) {
        ArrayList<ArrayList<Integer>> arr = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            ArrayList<Integer> row = new ArrayList<>();
            for (int j = 0; j < n; j++) {
                row.add(-1);
            }
            arr.add(row);
        }

        arr.get(0).set(0, 0);
        if (!solve(0, 0, 1, n, arr)) {
            return new ArrayList<>();
        }
        return arr;
    }

    public boolean solve(int r, int c, int count, int n, ArrayList<ArrayList<Integer>> arr) {
        if (count == n * n) {
            return true;
        }

        for (int i = 0; i < 8; i++) {
            int ni = r + rows[i];
            int nj = c + cols[i];

            if (ni >= 0 && ni < n && nj >= 0 && nj < n && arr.get(ni).get(nj) == -1) {
                arr.get(ni).set(nj, count);
                if (solve(ni, nj, count + 1, n, arr)) {
                    return true;
                }
                arr.get(ni).set(nj, -1); // backtrack
            }
        }
        return false;
    }
}