class Solution {
    public long maxProduct(int[] nums) {
        long absMax1 = 0, absMax2 = 0;
        
        for (int num : nums) {
            long absVal = Math.abs((long) num);
            if (absVal > absMax1) {
                absMax2 = absMax1;
                absMax1 = absVal;
            } else if (absVal > absMax2) {
                absMax2 = absVal;
            }
        }
        
        return absMax1 * absMax2 * 100000L;
    }
}