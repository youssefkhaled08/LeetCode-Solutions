class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int maxSum = 0;

        for(int i = 0; i < k; i++){
            maxSum += nums[i];
        }
        int currentSum = maxSum;
        for(int i = k; i < nums.length; i++){
            currentSum = currentSum + nums[i] - nums[i - k];
            maxSum = Math.max(maxSum, currentSum);
        }

        return (double) maxSum/k;
    }
}