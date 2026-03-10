public class SubsetTarget {

    static boolean subsetTarget(int[] arr, int sum) {

        int n = arr.length;
        boolean[][] dp = new boolean[n + 1][sum + 1];

        // If sum = 0, subset is always possible
        for (int i = 0; i <= n; i++) {
            dp[i][0] = true;
        }

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= sum; j++) {

                if (j < arr[i - 1])
                    dp[i][j] = dp[i - 1][j];
                else
                    dp[i][j] = dp[i - 1][j] || dp[i - 1][j - arr[i - 1]];
            }     
        }

        return dp[n][sum];
    }

    public static void main(String args[]) {

        int arr[] = {3, 34, 4, 12, 5, 2};
        int sum = 9;

        if (subsetTarget(arr, sum)) {xx
            System.out.println("true");
        } else {
            System.out.println("false");
        }
    }
}