class Solution {
    public int[] searchRange(int[] nums, int target) {
        int[] answer = { -1, -1 };
        answer[0] = binarySearch(nums, target, true);
        answer[1] = binarySearch(nums, target, false);
        
        return answer;
    }

    private int binarySearch(int[] nums, int target, boolean isFirst) {
        int left = 0;
        int right = nums.length - 1;
        int result = -1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (target == nums[mid]) {
                result = mid;
                if (isFirst) {
                    right = mid - 1;
                } else {
                    left = mid + 1;
                }
            } else if (nums[mid] > target) {
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        return result;
    }
}