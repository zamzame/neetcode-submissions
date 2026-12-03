class Solution {
    int computeAllProducts(int[] nums, int index){
        int[] prefs= new int[index];
        int[] suffs= new int[nums.length -index-1];
        Map<Integer,Integer> prodMap = new HashMap<>();
        int result=0;
        if (prodMap.containsKey(nums[index])){
            return prodMap.get(nums[index]);
        }
        if (index > 0){
            for(int i=0; i<index;i++){
                prefs[i] = nums[i];
            }
        }
        if (index < nums.length-1)
            for(int i=index+1; i<nums.length;i++){
                suffs[i-index-1] = nums[i];
            }
        if (prefs.length>0 && suffs.length>0) {
            result = Arrays.stream(prefs).reduce(1, (x, y) -> (x * y)) *
                    Arrays.stream(suffs).reduce(1, (x, y) -> (x * y));
        }
        else if (prefs.length>0) {
            result = Arrays.stream(prefs).reduce(1, (x, y) -> (x * y));
        }
        else if (suffs.length>0) {
            result = Arrays.stream(suffs).reduce(1, (x, y) -> (x * y));
        }
        if (!prodMap.containsKey(nums[index])){
            prodMap.put(nums[index], result);
        }
        return result;
    }
    public int[] productExceptSelf(int[] nums) {
        // nums = [1,2,4,6]
        int[] output = new int[nums.length];
        for(int i=0; i< nums.length;i++){
            output[i]=computeAllProducts(nums,i);
        }
        return output;
    }
}  
