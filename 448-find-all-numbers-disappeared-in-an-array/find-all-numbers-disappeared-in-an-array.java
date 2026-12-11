class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {

        int n = nums.length;
        ArrayList<Integer> l1 = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            if (nums[Math.abs(nums[i]) - 1] > 0) {
                nums[Math.abs(nums[i]) - 1] *= -1;
            }
        }

        for (int i = 0; i < n; i++) {
            if (nums[i] > 0) {
                l1.add(i + 1);
            }
        }

        return l1;
    }
}

/*

 0  1  2  3  4  5  6  7
-4 -3  -2 -7  8  2 -3 -1

*/