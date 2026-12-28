class Solution {
    public int maxProduct(int[] nums) {
        // maintain two variable to hold the min and max 

        int maxtillnow = nums[0];
        int mintillnow = nums[0];
        int result = nums[0];

        for (int i = 1; i < nums.length; i++) {
            int tempmax = Math.max(nums[i], Math.max(maxtillnow * nums[i], mintillnow * nums[i]));
            int tempMIn = Math.min(nums[i], Math.min(maxtillnow * nums[i], mintillnow * nums[i]));
            maxtillnow = tempmax;
            mintillnow = tempMIn;

            result = Math.max(result, maxtillnow);
        }

        return result;
    }
}