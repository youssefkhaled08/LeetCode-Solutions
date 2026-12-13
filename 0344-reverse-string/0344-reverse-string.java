class Solution {
    public void reverseString(char[] s) {
        int left = 0;
        int right = s.length - 1;

        while(left < right){
            swap(s, left, right);
            left++;
            right--;
        }  
    }
    private void swap(char[] letters, int i, int j){
        char temp = letters[i];
        letters[i] = letters[j];
        letters[j] = temp;
    }
}