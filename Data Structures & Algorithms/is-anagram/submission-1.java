class Solution {
    public boolean isAnagram(String s, String t) {
        char[] chars1 = s.toCharArray();
        
        // 2. Sort the array
        Arrays.sort(chars1);

        char[] chars2 = t.toCharArray();
        
        // 2. Sort the array
        Arrays.sort(chars2);
        
        if ((s.length() != t.length()) ){return false;}
       else if( Arrays.equals(chars1, chars2)){return true;}
       else{
        return false;
       }

        
    }
}
