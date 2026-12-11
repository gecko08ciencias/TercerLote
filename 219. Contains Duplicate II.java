//219. Contains Duplicate II
class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        Map<Integer, Integer> ultima = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            if(ultima.containsKey(nums[i])  &&  i - ultima.get(nums[i]) <= k){
                return true;
            }

            ultima.put(nums[i], i);
        }
        return false;
    }
}
