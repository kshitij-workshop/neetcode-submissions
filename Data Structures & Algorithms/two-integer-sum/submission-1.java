class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> set = new HashMap<>();
        int[] ans = new int[2];

        for(int i=0; i<nums.length; i++) {
            set.put(nums[i], i);
        }

        for(int i=0; i<nums.length; i++) {
            if(set.containsKey(target - nums[i])) {
                int idx = set.get(target - nums[i]);
                if(idx == i) continue;
                ans[0] = i;
                ans[1] = idx;
                return ans;
            }
        }
        return ans;
    }
}
