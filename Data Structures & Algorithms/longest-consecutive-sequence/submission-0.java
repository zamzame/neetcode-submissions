class Solution {
    public int longestConsecutive(int[] nums) {
        Arrays.sort(nums);
        Set<Integer> numSet = new HashSet<>(nums.length);

        for(int num: nums){
            numSet.add(num);
        }

        int longest = 0;
        
        for(int num: numSet){
            int len = 0;
            if(!numSet.contains(num-1)){
                int currNum = num;
                len++;

                while(numSet.contains(currNum+1)){
                    currNum++;
                    len++;
                }
            }
            longest = longest < len ? len : longest;
        }

        // int[] consecutive= new int[nums.length];
        
        // int longest = 0;
        
        // for (int i=0, j=0; i< nums.length; i++){
        //     if (j == 0){
        //         consecutive[j++]=nums[i];
        //     }else {
                
        //         if ((nums[i]-nums[i-1])<=1){
        //             if (nums[i]!=consecutive[j-1]){
        //                 consecutive[j++]= nums[i];
        //                 longest = (longest < j)? j : longest;
        //             }
        //         }else{
                    
        //             Arrays.fill(consecutive,0);
        //             j=0;
        //             continue;
        //         }
        //     }
        // }
        return longest;
    }
}
