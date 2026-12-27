

class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> set = new HashSet<Integer>();
        for (int i = 0; i < nums.length; i++) {
            set.add(nums[i]);
        }

        int maxLength = 0;

        for (int i = 0; i < nums.length; i++) {
            int current = nums[i];

            // Only start if 'current' is the start of a sequence
            if (!set.contains(current - 1)) {
                int streak = 1;

                while (set.contains(current + 1)) {
                    current++;
                    streak++;
                }

                if (streak > maxLength) {
                    maxLength = streak;
                }
            }
        }

        return maxLength;
    }
}