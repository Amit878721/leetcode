class Solution {
    public void moveZeroes(int[] nums) {
        int i = 0; // jaha next non-zero element ko rakhna hai

        // Step 1: Non-zero elements ko front me laao
        for (int j = 0; j < nums.length; j++) {
            if (nums[j] != 0) {
                nums[i] = nums[j];
                i++;
            }
        }

        // Step 2: Baaki bache positions ko zero se fill kar do
        while (i < nums.length) {
            nums[i] = 0;
            i++;
        }
    }
}
