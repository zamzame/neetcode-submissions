class Solution {
public static int[] topKFrequent(int[] nums, int k) {
//        Input: nums = [1,2,2,3,3,3], k = 2
    Map<Integer,Integer> numsMap= new HashMap<>();
    List<Integer> outputList = new ArrayList<>();
    //Calculate the frequent times of each element in nums
    for(int i: nums){
        if (numsMap.containsKey(i)){
            int curVal = numsMap.get(i);
            numsMap.put(i, ++curVal);
        }
        else{
            numsMap.put(i,1);
        }
    }
    //Create a list of the HashMap EntrySet
    List<Map.Entry<Integer, Integer>> listNumsMap= new ArrayList<>(numsMap.entrySet());
    //Sort the list over the values
    listNumsMap.sort(Map.Entry.comparingByValue());

    for(int i=listNumsMap.size()-1, c=0; i>=0 && c<k;i--,c++){
        outputList.add(listNumsMap.get(i).getKey());
    }

    int[] outputArr=outputList.stream().mapToInt(Integer::intValue).toArray();

    return outputArr;
}
}
