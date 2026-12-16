class Solution {
    public int findNumbers(int[] nums) {
        int mainCount = 0;
        for(int i=0;i<nums.length;i++){
            int count = 0;
            if(nums[i] == 0){
                count = 1;
            }
            else{
                nums[i] = Math.abs(nums[i]);
                while(nums[i]>0){
                    nums[i] = nums[i]/10;
                    count++;
                }
            }

            if(count%2 == 0){
                mainCount++;
            }
        }
        return mainCount;
    }
}