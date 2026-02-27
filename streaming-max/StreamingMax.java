import java.util.*;

public class StreamingMax {

    public static int[] maxSlidingWindow(int[] nums, int k) {

        Deque<Integer> dq = new ArrayDeque<>();
        int n = nums.length;
        int[] ans = new int[n - k + 1];

        for(int i = 0; i < n; i++) {

            while(!dq.isEmpty() &&
                  dq.peekFirst() <= i - k)
                dq.pollFirst();

            while(!dq.isEmpty() &&
                  nums[dq.peekLast()] < nums[i])
                dq.pollLast();

            dq.offerLast(i);

            if(i >= k - 1)
                ans[i - k + 1] = nums[dq.peekFirst()];
        }

        return ans;
    }
}