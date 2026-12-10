class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer, Integer> numsMap = new HashMap<>();
        for(int i=0; i<nums.length; i++) {
            numsMap.put(nums[i], i);
        }

        for(int[] ops: operations) {
            int oldNum = ops[0];
            int newNum = ops[1];
            int idx = numsMap.get(oldNum);
            nums[idx] = newNum;
            numsMap.remove(oldNum);
            numsMap.put(newNum, idx);
        }
    
        
        return nums;
    }
}