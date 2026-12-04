class Solution {
    public int lengthOfLongestSubstring(String s) {

        Set<String> subSet = new HashSet<>();
        char prev = '\u0000';
        int maxLen = 0;
        int len = 0;
        Set<Character> cs = new HashSet<>();
        int left = 0;
        char[] chars = s.toCharArray();
        for(int i = 0; i< chars.length; i++){
            
            if (!cs.contains(chars[i])){
               len++;
               cs.add(chars[i]);
               prev = chars[i];
            }
            else {
                maxLen = Math.max(len, maxLen);
    
                
                while(cs.contains(chars[i])){
                    cs.remove(chars[left++]);
                    len--;
                }
                prev = chars[i];
                cs.add(chars[i]);
                len++;
            }
        }    

        return Math.max(len, maxLen);
    }
}
