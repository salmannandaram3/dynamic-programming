public class Triangle {
    public static int minimumTotal(int[][] triangle) {
        int n = triangle.length;
        int dp[] = new int[n];
        dp[0] = triangle[0][0];
        for (int i = 1; i < n; i++) {
            dp[i] = dp[i - 1] + triangle[i][i];
            for (int j = i - 1; j > 0; j--) {
                dp[j] = Math.min(dp[j], dp[j - 1]) + triangle[i][j];
            }
            dp[0] = dp[0] + triangle[i][0];
        }
        int min = Integer.MAX_VALUE;
        for (int i = 0; i < n; i++) {
            min = Math.min(min, dp[i]);
        }
        return min;
    }

    public static void main(String args[]) {
        int triangle[][] = {
                {2},
                {3, 4},
                {6, 5, 7},
                {4, 1, 8, 3}
        };

        int result = minimumTotal(triangle);
        System.out.println("Minimum Path Sum in Triangle = " + result);
    }
}
