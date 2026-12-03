class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        
        List<List<Integer>> resultList = new ArrayList<>();

        Arrays.sort(nums);

        for(int i=0; i< nums.length - 2;i++){


            if(i>0 && nums[i]==nums[i-1])
                continue;

            int left = i+1;
            int right = nums.length-1;

            while(left < right){
                if (i==left)
                    left++;
                if(i==right)
                    right--;
                
                long sum = (long) nums[i] + nums[left]+nums[right];

                if (sum==0 ){
                    List<Integer> row = new ArrayList<>();
                    row= List.of(nums[i] , nums[left++] , nums[right--]);

                    // if(!resultList.contains(row))
                        resultList.add(row);
                }else if (sum > 0 ){
                    right--;
                } else if (sum<0 ){
                    left++;
                }

            }
            
        }

        Set<List<Integer>> resultSet = new HashSet<>(resultList);
         

        resultList = new ArrayList<>(resultSet);
        return resultList;
    }
}
