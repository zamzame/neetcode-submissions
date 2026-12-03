class Solution {

    public static String encode(List<String> strs) {
        if (strs.isEmpty() || strs==null)
            return new String();
        String encoded = new String();
        for(String str: strs){

                encoded+=str.length()+"#"+str;

        }
        return encoded;
    }

    public static List<String> decode(String str) {
        if (str.isEmpty())
            return new ArrayList<String>();
        int i=0;
        List<String> strsList = new ArrayList<>();

        while(i<str.length()){
            int s=str.indexOf('#',i);
            int len = Integer.parseInt(str.substring(i,s));
            i+=s-i+1;
            String e=str.substring(i,len+i);
            strsList.add(e);
            i+=len;
        }

        return strsList;
    }
}
