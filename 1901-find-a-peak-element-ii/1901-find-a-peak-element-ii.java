
class Solution {
    public int[] findPeakGrid(int[][] mat) {

        int low = 0;
        int high = mat[0].length - 1;

        while (low <= high) {

            int mid = low + (high - low) / 2;
            int max = 0;

            for (int i = 0; i < mat.length; i++) {
                if (mat[i][mid] > mat[max][mid]) {
                    max = i;
                }
            }

            if ((mid == 0 || mat[max][mid] > mat[max][mid - 1]) &&
                (mid == mat[0].length - 1 || mat[max][mid] > mat[max][mid + 1])) {

                return new int[]{max, mid};
            }

            else if (mid > 0 && mat[max][mid] < mat[max][mid - 1]) {
                high = mid - 1;
            }

            else {
                low = mid + 1;
            }
        }

        return new int[]{-1, -1};
    }
}
