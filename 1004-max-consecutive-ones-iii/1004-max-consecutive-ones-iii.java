class Solution {
    public int longestOnes(int[] nums, int k) {
        int begin = 0;
        int end = 0;
        int zeros = 0;
        int maxLen = 0;

        while(end < nums.length){
            if(nums[end] == 0) zeros++;
            end++;

            while(zeros > k){
                if(nums[begin] == 0) zeros--;
                begin++;
            }

            maxLen = Math.max(maxLen, end - begin);
        }
        return maxLen;
    }
}