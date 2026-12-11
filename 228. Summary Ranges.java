//228. Summary Ranges
class Solution {
    public List<String> summaryRanges(int[] nums) {
        List<String> resultado = new ArrayList<>();
        int i = 0;
        while (i< nums.length){
            int j = i;
            while (j + 1 < nums.length && nums[j + 1] == nums[j] + 1){
                j++;
                
             }
            if (i == j) {
            resultado.add("" + nums[i]);
            } else {
            resultado.add(nums[i] + "->" + nums[j]);
            }
            i = j + 1; 

        }
        return resultado;
    }
}
