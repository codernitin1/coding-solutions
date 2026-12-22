class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        return solve(0, 0, nums, target);
    }

    private int solve(int cs, int i, int[] nums, int target) {
        if (i == nums.length) {
            if (cs == target) {
                return 1;
            } else {
                return 0;
            }
        }
        int op1 = solve(cs + nums[i], i + 1, nums, target);
        int op2 = solve(cs - nums[i], i + 1, nums, target);

        return op1 + op2;
    }
}
