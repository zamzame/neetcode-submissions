class Solution {
        public static List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> output = new ArrayList<>();
        Map<String, List<String>> result = new HashMap<>();
        for(String myStr: strs){
            char[] sArr = myStr.toCharArray();
            Arrays.sort(sArr);
            String sortedStr = Arrays.toString(sArr);
            result.putIfAbsent(sortedStr, new ArrayList<>());
            result.get(sortedStr).add(myStr);
        }
        return new ArrayList<>(result.values());
    }

}
