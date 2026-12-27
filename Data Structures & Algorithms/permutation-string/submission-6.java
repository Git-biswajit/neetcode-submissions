class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int[] char1 = new int[26];
        int[] char2 = new int[26];
        for(int i=0;i<s1.length();i++){
            char1[s1.charAt(i)-'a']++;
        }
        int left =0;
        for(int right=0;right<s2.length();right++){
            char2[s2.charAt(right)-'a']++;
            int len = right-left+1;
            if(len>s1.length()){
                char2[s2.charAt(left)-'a']--;
                left++;
            }
            if(Arrays.equals(char1,char2)){
                return true;
            }
        }
        return false;        
    }
}
