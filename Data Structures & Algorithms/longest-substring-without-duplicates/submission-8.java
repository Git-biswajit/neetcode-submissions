class Solution {
    public int lengthOfLongestSubstring(String s) {
        if(s.length()==0){
            return 0;
        }
        int n = s.length();
        int left =0;
        int maxLen = Integer.MIN_VALUE;
        Set<Character> set = new HashSet<>();
        for(int right=0;right<n;right++){
            while(set.contains(s.charAt(right))){
                set.remove(s.charAt(left));
                left++;
            } 
            set.add(s.charAt(right));
            int len = right-left+1;
            maxLen = Math.max(len,maxLen);
        }
        return maxLen;
    }
}
