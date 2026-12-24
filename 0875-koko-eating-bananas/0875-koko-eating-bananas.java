class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int left = 1;
        int right = 0;
        for(int pile : piles){
            right = Math.max(right, pile);
        }
        while(left <= right){
            int mid = left + (right - left) / 2;
            if(feasible(piles, h, mid)) right = mid - 1;
            else left = mid + 1;
        }
        return left;
        
    }
    private boolean feasible(int[] piles, int h, int rate){
        int hoursNeeded = 0;
        for(int pile : piles){
            hoursNeeded += (pile + rate - 1) / rate;
            if(hoursNeeded > h) return false;
        }
        return true;
    }
}