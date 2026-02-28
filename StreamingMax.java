import java.util.*;

class StreamingMax {
    public int[] maxSlidingWindow(int[] nums, int k) {
        Deque<Integer> dq = new ArrayDeque<>();
        int[] result = new int[nums.length - k + 1];
        int index = 0;

        for (int i = 0; i < nums.length; i++) {

            // Remove elements out of window
            if (!dq.isEmpty() && dq.peek() == i - k)
                dq.poll();

            // Remove smaller elements
            while (!dq.isEmpty() && nums[dq.peekLast()] < nums[i])
                dq.pollLast();

            dq.offer(i);

            if (i >= k - 1)
                result[index++] = nums[dq.peek()];
        }
        return result;
    }
}