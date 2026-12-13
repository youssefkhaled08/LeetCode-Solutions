class Solution {
    public int[] sortArrayByParityII(int[] nums) {
        int evenPtr = 0;
        int oddPtr = 1;
        int length = nums.length;

        while (evenPtr < length && oddPtr < length){
            if(nums[evenPtr] % 2 == 0){
                evenPtr += 2;
            }else if(nums[oddPtr] % 2 != 0){
                oddPtr += 2;
            } else{
                swap(nums, evenPtr, oddPtr);
            }
        }
        return nums;
    }

    private void swap(int[] nums, int i, int j){
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
}