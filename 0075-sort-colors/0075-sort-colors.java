class Solution {
    public void sortColors(int[] nums) {
        int zerosPtr = 0;
        int current = 0;
        int twosPtr = nums.length - 1;
        int temp;

        while(current <= twosPtr){
            if(nums[current] == 0){
                temp = nums[zerosPtr];
                nums[zerosPtr] = nums[current];
                nums[current] = temp;
                zerosPtr++;
                current++;
            }else if(nums[current] == 2){
                temp = nums[twosPtr];
                nums[twosPtr] = nums[current];
                nums[current] = temp;
                twosPtr--; 
            }else{
                current++;
            }
        }
    }
}