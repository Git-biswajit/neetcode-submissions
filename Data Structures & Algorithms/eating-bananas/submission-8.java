class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int n = piles.length;
        int left =1;
        int maxElement = 0;
        for(int pile:piles){
            maxElement = Math.max(maxElement,pile);
        }
        int right = maxElement;
        while(left<right){
            int mid = left + (right-left)/2;
            if(isPossible(piles,mid,h)){
                right = mid;
            }
            else{
                left = mid+1;
            }
        }
        return right;      
        
    }
    public boolean isPossible(int[] piles, int mid, int h){
        int time =0;
        for(int pile:piles){
            time = time  + (int) Math.ceil((double) pile/mid);
        }
        return time<=h;
    }
}
