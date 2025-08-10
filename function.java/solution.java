class solution {
    public static void main(String[] args) {
        // Solution sol = new Solution();
        int[] nums = {1, 3, 2, 2};
        int target = 4;
        
        int[] result = twoSum(nums, target);
    }
    public int[] twoSum(int[] nums, int target) {
        int n = nums.length;
        
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (nums[i] + nums[j] == target) {
                    return new int[]{i, j}; 
                }
            }
        }
        
        return new int[]{}; 
    }
}
