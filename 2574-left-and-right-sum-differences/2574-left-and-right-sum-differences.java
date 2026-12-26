class Solution {
    public int[] leftRightDifference(int[] nums) {
        int[] leftSum = new int[nums.length];
        int[] rightSum = new int[nums.length];
        leftSum[0] = 0;
        rightSum[rightSum.length-1] = 0;
        int t = 1;
        int p = rightSum.length-2;
        for(int i=0;i<nums.length-1;i++){
            leftSum[t] = leftSum[t-1] + nums[i];
            t++;
        }
        for(int i=nums.length-1;i>0;i--){
            rightSum[p] = rightSum[p+1] + nums[i];
            p--;
        }
        int[] answer = new int[nums.length];
        for(int i=0;i<answer.length;i++){
            answer[i] = Math.abs(leftSum[i] - rightSum[i]);
        }
        return answer;
    }
}