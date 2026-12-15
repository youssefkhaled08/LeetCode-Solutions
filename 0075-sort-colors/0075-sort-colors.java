class Solution {
    public void sortColors(int[] nums) {
        int zerosCounter = 0;
        int onesCounter = 0;

        for(int num: nums){
            if(num == 0)
                zerosCounter++;
            else if(num == 1)
                onesCounter++;
        }

        for(int i = 0; i < zerosCounter; i++)
            nums[i] = 0;
        for(int i = zerosCounter; i < zerosCounter + onesCounter; i++)
            nums[i] = 1;
        for(int i = zerosCounter + onesCounter; i < nums.length; i++)
            nums[i] = 2;
    }
}