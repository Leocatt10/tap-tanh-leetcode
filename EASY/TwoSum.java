package EASY;

class Solution {
    public int[] twoSum(int[] nums, int target) {

        int[] tim = new int[2];

        for (int i = 0; i < nums.length; i++) {

            for (int j = i + 1; j < nums.length; j++) {

                if (nums[i] + nums[j] == target) {

                    tim[0] = i;
                    tim[1] = j;

                    return tim;
                }
            }
        }

        return new int[0];
    }
}