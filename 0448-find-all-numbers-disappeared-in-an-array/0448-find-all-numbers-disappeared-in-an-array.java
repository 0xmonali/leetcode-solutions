class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        Arrays.sort(nums);

        List<Integer> result = new ArrayList<>();

        int j = 0;

        for (int i = 1; i <= nums.length; i++) {
            while (j < nums.length && nums[j] < i) {
                j++;
            }

            if (j == nums.length || nums[j] != i) {
                result.add(i);
            }
        }

        return result;
    }
}