class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        Set<Integer> answer = new HashSet<>();
        Arrays.sort(nums1);
        for (int num : nums2) {
            if (binarySearch(nums1, num))
                answer.add(num);
        }
        return answer.stream().mapToInt(Integer::intValue)
                .toArray();
    }

    private boolean binarySearch(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (target == nums[mid])
                return true;
            else if (nums[mid] > target)
                right = mid - 1;
            else
                left = mid + 1;
        }
        return false;
    }
}