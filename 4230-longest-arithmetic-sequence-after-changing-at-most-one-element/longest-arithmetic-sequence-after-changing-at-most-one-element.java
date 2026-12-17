class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        int[] left = new int[n];
        int[] right = new int[n];

        left[0] = 1;
        int ans = 1;
        for (int i = 1; i < n; i++) {
            if (i >= 2 && nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]) {
                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 2;
            }
            ans = Math.max(ans, left[i]);
        }

        right[n - 1] = 1;
        for (int i = n - 2; i >= 0; i--) {
            if (i + 2 < n && nums[i + 1] - nums[i] == nums[i + 2] - nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 2;
            }
            ans = Math.max(ans, right[i]);
        }

        for (int i = 0; i < n; i++) {
            // Extend left run or right run by 1 using index i
            if (i > 0) {
                ans = Math.max(ans, left[i - 1] + 1);
            }
            if (i + 1 < n) {
                ans = Math.max(ans, right[i + 1] + 1);
            }

            // Bridge across index i between i - 1 and i + 1
            if (i > 0 && i + 1 < n) {
                int span = nums[i + 1] - nums[i - 1];
                if (span % 2 == 0) {
                    int d = span / 2;
                    int len = 3;
                    if (i > 1 && nums[i - 1] - nums[i - 2] == d) {
                        len += left[i - 1] - 1;
                    }
                    if (i + 2 < n && nums[i + 2] - nums[i + 1] == d) {
                        len += right[i + 1] - 1;
                    }
                    ans = Math.max(ans, len);
                }
            }
        }

        return ans;
    }
}
