class Solution {

    public int minEatingSpeed(int[] piles, int h) {

        int l = 1;
        int r = 0;

        // find max
        for (int x : piles) {
            if (x > r) r = x;
        }

        while (l < r) {

            int k = (l + r) / 2;

            long time = 0;

            for (int x : piles) {
                time += (x + k - 1) / k;
            }

            if (time <= h) {
                r = k;
            } else {
                l = k + 1;
            }
        }

        return l;
    }
}