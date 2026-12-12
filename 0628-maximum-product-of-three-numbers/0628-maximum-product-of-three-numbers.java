class Solution {
    public int maximumProduct(int[] nums) {
        Arrays.sort(nums);
        int product = 1;
        // if(nums.length<=3){
        //     for(int i=0;i<nums.length;i++){
        //         product = product * nums[i];
        //     }
        // }
        // else{
            int product1 = 1;
            int product2 = 1;
            for(int i=nums.length-1;i>nums.length-4;i--){
                product1 = product1 * nums[i];
            }
            for(int i=0;i<=1;i++){
                product2 = product2 * nums[i];
            }
            product2 = product2 * nums[nums.length-1];
            if(product1 > product2){
                product = product1;
            }
            else{
                product = product2;
            }
        // }
        return product;
    }
}