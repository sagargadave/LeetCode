class Solution {
    public int removeDuplicates(int[] nums) {

        int j = 0, n = nums.length;

        for (int i = 0; i < n; i++) {
            if (nums[i] != nums[j]) {
                nums[++j] = nums[i];
            }
        }

        return j + 1;
    }
}