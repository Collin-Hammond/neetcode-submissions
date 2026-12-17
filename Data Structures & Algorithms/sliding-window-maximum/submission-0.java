class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int[] output = new int[nums.length - k + 1];

        Deque<Integer> deque = new ArrayDeque<>();
        int count = 0;

        for (int right = 0; right < nums.length; right++) {

            // Remove indices outside the window
            if (!deque.isEmpty() && deque.peekFirst() <= right - k) {
                deque.pollFirst();
            }

            // Remove smaller elements from the back
            while (!deque.isEmpty() && nums[deque.peekLast()] < nums[right]) {
                deque.pollLast();
            }

            // Add current index
            deque.offerLast(right);

            // Record maximum once window reaches size k
            if (right >= k - 1) {
                output[count] = nums[deque.peekFirst()];
                count++;
            }
        }

        return output;
    }
}