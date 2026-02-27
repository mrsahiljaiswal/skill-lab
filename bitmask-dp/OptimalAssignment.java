import java.util.*;

public class OptimalAssignment {

    static int[][] cost;
    static int[] dp;
    static int N;

    public static int solve(int mask) {

        int task = Integer.bitCount(mask);

        if(task == N)
            return 0;

        if(dp[mask] != -1)
            return dp[mask];

        int ans = Integer.MAX_VALUE;

        for(int worker=0; worker<N; worker++) {

            if((mask & (1<<worker)) == 0) {

                ans = Math.min(ans,
                        cost[worker][task] +
                        solve(mask | (1<<worker)));
            }
        }

        return dp[mask] = ans;
    }

    public static int minimumCost(int[][] c) {

        cost = c;
        N = c.length;

        dp = new int[1<<N];
        Arrays.fill(dp,-1);

        return solve(0);
    }
}