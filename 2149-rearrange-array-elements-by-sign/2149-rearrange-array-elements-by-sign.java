class Solution {
    public int[] rearrangeArray(int[] nums) {
        int even = 0;
        int odd =  1;
        int [] result = new int[nums.length];
        for (int i = 0; i<nums.length ; i++){
            if (nums[i] > 0) {
                result[even] = nums[i];
                even += 2;
            }
            else {
                result[odd] = nums[i];
                odd +=2;
            }
        }
        return result;
    }
}