class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int[] indexOf = new int[1_000_001];

        for (int i = 0; i < nums.length; i++) {
            indexOf[nums[i]] = i;
        }

        for (int[] op : operations) {
            int oldVal = op[0];
            int newVal = op[1];

            int idx = indexOf[oldVal];
            nums[idx] = newVal;
            indexOf[newVal] = idx;
        }

        return nums;
    }
}