class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int left = 0;
        int right = 0;
        for(int weight : weights){
            left = Math.max(left, weight);
            right += weight;
        }
        while(left <= right){
            int mid = left + (right - left) / 2;
            if(feasible(weights, days, mid)) right = mid - 1;
            else left = mid + 1;
        }
        return left;
        
    }
    private boolean feasible(int[] weights, int days, int capacity){
        int daysNeeded = 1;
        int total = 0;

        for(int weight : weights){
            total += weight;
            if(total > capacity){
                total = weight;
                daysNeeded++;
                if(daysNeeded > days)
                    return false;
            }
        }
        return true;
    }
}