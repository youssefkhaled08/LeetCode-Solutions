class Solution {
    public int minDays(int[] bloomDay, int m, int k) {
        if ((long) m * k > bloomDay.length)
            return -1;
        int left = Integer.MAX_VALUE;
        int right = Integer.MIN_VALUE;
        for (int bloom : bloomDay) {
            left = Math.min(left, bloom);
            right = Math.max(right, bloom);
        }
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (feasible(bloomDay, m, k, mid)) {
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        return left;

    }

    private boolean feasible(int[] bloomDay, int m, int k, int day) {
        int inRow = 0;
        int bouquets = 0;
        for (int bloom : bloomDay) {
            if (bloom <= day) {
                inRow++;
            } else {
                inRow = 0;
            }
            if (inRow == k) {
                bouquets++;
                inRow = 0;
            }
        }
        return bouquets >= m;
    }
}