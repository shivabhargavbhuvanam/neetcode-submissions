class Solution {
    public boolean isAnagram(String s, String t) {
        int[] hm=new int[26];
        for(Character c:s.toCharArray()){
            hm[c-'a']++;
        }
        int count=0; 
        for(Character c:t.toCharArray()) {
            if(hm[c-'a']==0){
                return false;
            }
            hm[c-'a']--;
            count++;
        }
        return count==s.length();
    }
}
