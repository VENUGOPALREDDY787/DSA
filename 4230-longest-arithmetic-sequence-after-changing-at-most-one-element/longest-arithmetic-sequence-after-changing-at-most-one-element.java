class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;

        if (n <= 2) return n;

        int[] left = new int[n];
        int[] right = new int[n];

        // Build left array
        left[0] = 1;
        left[1] = 2;

        int d = nums[1] - nums[0];

        for (int i = 2; i < n; i++) {
            if ((long) nums[i] - nums[i - 1] == d) {
                left[i] = left[i - 1] + 1;
            } else {
                d = nums[i] - nums[i - 1];
                left[i] = 2;
            }
        }

        // Build right array
        right[n - 1] = 1;
        right[n - 2] = 2;

        d = nums[n - 1] - nums[n - 2];

        for (int i = n - 3; i >= 0; i--) {
            if ((long) nums[i + 1] - nums[i] == d) {
                right[i] = right[i + 1] + 1;
            } else {
                d = nums[i + 1] - nums[i];
                right[i] = 2;
            }
        }

        int base = 2;

        // Existing arithmetic subarrays
        for (int i = 0; i < n; i++) {
            base = Math.max(base, left[i]);
        }

        // Change one element
        for (int i = 0; i < n; i++) {

            // Extend from left
            if (i >= 1) {
                base = Math.max(base, left[i - 1] + 1);
            }

            // Extend from right
            if (i <= n - 2) {
                base = Math.max(base, right[i + 1] + 1);
            }

            // Join left and right
            if (i >= 1 && i <= n - 2) {

                long diff = (long) nums[i + 1] - nums[i - 1];

                if (diff % 2 == 0) {
                    long targetD = diff / 2;

                    int l = 1;
                    int r = 1;

                    if (i >= 2 &&
                        (long) nums[i - 1] - nums[i - 2] == targetD) {
                        l = left[i - 1];
                    }

                    if (i <= n - 3 &&
                        (long) nums[i + 2] - nums[i + 1] == targetD) {
                        r = right[i + 1];
                    }

                    base = Math.max(base, l + 1 + r);
                }
            }
        }

        return Math.min(base, n);
    }
}