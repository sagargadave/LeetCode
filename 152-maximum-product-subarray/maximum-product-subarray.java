class Solution {
    public int maxProduct(int[] nums) {

        int product = nums[0], curr_product = nums[0], n = nums.length;

        for (int i = 0; i < n; i++) {

            curr_product = nums[i];
            
            for (int j = i + 1; j < n; j++) {

                curr_product *= nums[j];
                product = Math.max(curr_product, product);
            }

            product = Math.max(nums[i], product);
        }

        return product;
    }
}
