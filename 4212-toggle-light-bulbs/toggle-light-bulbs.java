import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] state = new int[101]; // 0 = off, 1 = on
        for (int bulb : bulbs) {
            state[bulb] ^= 1; // toggle on/off (odd count stays on)
        }

        List<Integer> result = new ArrayList<>();
        for (int i = 1; i <= 100; i++) {
            if (state[i] == 1) {
                result.add(i);
            }
        }
        return result;
    }
}
