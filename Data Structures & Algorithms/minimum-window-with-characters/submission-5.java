class Solution {
    public String minWindow(String s, String t) {
        if (s.length() < t.length()) {
            return "";
        }
        int nt = t.length();
        int start =0;
        int minLen =  Integer.MAX_VALUE;
        int[] freqt = new int[128];
        for(int i=0;i<nt;i++){
            freqt[t.charAt(i)]++;
        }
        int ns = s.length();
        int[] freqs = new int[128];
        int left =0;
        for(int right=0;right<ns;right++){
            freqs[s.charAt(right)]++;
            while(isValid(freqs,freqt)){
                int len = right-left+1;
                if(len<minLen){
                    start = left;
                    minLen = len;
                }
                freqs[s.charAt(left)]--;
                left++;
            }
        }
        if (minLen == Integer.MAX_VALUE) {
            return "";
        }

         return s.substring(start,start+minLen);
    } 
    
    public boolean isValid(int[] freqs,int[] freqt){
        for(int i=0;i<128;i++){
            if(freqt[i]>freqs[i]){
                return false;
            }
        }
        return true;
    }
}
