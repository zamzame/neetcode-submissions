class Solution {
    public static int[] topKFrequent(int[] nums, int k) {
        // //        Input: nums = [1,2,2,3,3,3], k = 2

        Map<Integer, Integer> frqMap = new HashMap<>();

        int frqNum = 0;
        int frq = 0;
        int[] result = new int[k];
        Arrays.sort(nums);
        for(int i=0; i< nums.length;i++){

            if (i==0){
                frq++;
                frqNum = nums[i];
            }else if ( nums[i-1]==nums[i]){
                frq++;
            }else{
                frqMap.put(frqNum, frq);
                frqNum = nums[i];
                frq=1;
            }
        }
        frqMap.put(frqNum, frq);


        List<Map.Entry> frqList = frqMap.entrySet()
                .stream()
                .sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
                .collect(Collectors.toList());

        int j= 0;
        for(Map.Entry<Integer, Integer> entry: frqList){
            if(j<k){
                result[j]=entry.getKey();
                j++;
            }else
                break;
        }
            
        
        return result;
    }
}
































// //        Input: nums = [1,2,2,3,3,3], k = 2
//     Map<Integer,Integer> numsMap= new HashMap<>();
//     List<Integer> outputList = new ArrayList<>();
//     //Calculate the frequent times of each element in nums
//     for(int i: nums){
//         if (numsMap.containsKey(i)){
//             int curVal = numsMap.get(i);
//             numsMap.put(i, ++curVal);
//         }
//         else{
//             numsMap.put(i,1);
//         }
//     }
//     //Create a list of the HashMap EntrySet
//     List<Map.Entry<Integer, Integer>> listNumsMap= new ArrayList<>(numsMap.entrySet());
//     //Sort the list over the values
//     listNumsMap.sort(Map.Entry.comparingByValue());

//     for(int i=listNumsMap.size()-1, c=0; i>=0 && c<k;i--,c++){
//         outputList.add(listNumsMap.get(i).getKey());
//     }

//     int[] outputArr=outputList.stream().mapToInt(Integer::intValue).toArray();

//     return outputArr;
// }
// }
