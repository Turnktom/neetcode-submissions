class Solution {
    public int[] twoSum(int[] nums, int target) {
        // int[] ans = {};
        // int current = 0;
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++){
            map.put(nums[i], i);
        }
        int ans = 0;
        for (int i = 0; i < nums.length; i++){
            int current = target - nums[i];
            if (map.containsKey(current)){
                ans = i;
                for (int j = i + 1; j < nums.length; j++ ){
                    if (nums[j] == current){
                        return new int[] {ans, j};
                    }
                    if (nums[i] == nums[j]){
                        ans = j;
                    }       
                }
                
            }
        }
        return null;
    }
}
