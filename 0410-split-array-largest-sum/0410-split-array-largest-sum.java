class Solution {
    public int splitArray(int[] nums, int k) {
        int left = 0;
        int right = 0;
        for(int num : nums){
            left = Math.max(left, num);
            right += num;
        }

        while (left <= right){
            int mid = left + (right - left) / 2;
            if(feasible(nums, k, mid)) right = mid - 1;
            else left = mid + 1;
        }
        return left;
    }
    private boolean feasible(int[] nums, int k, int limit){
        int pieces = 1;
        int total = 0;

        for(int num : nums){
            total += num;
            if(total > limit){
                total = num;
                pieces++;
                if(pieces > k) return false;
            }
        }
        return true;
    }
}