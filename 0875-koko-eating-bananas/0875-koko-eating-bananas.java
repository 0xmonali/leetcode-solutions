class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        //Arrays.sort(piles);
        
        int max = piles[piles.length-1];
        for (int pile : piles) {
            max = Math.max(max, pile);
        }

        int low = 1;
        int high = max;
        while(low<=high) {
            int mid = low+(high - low)/2;
            long count = 0;
            for(int i = 0; i<piles.length ; i++){
                count += (piles[i]+mid-1)/mid;
            }
            if (count <= h) high = mid - 1 ;
            else low = mid+1;
        
        }
        return low;
    }
}