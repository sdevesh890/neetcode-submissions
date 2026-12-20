class Solution {
    private int max(int piles[])
    {
        int max = 0;
        for(int n:piles) 
        max = Math.max(max, n);

        return max;
    }
    private boolean calculateEating(int piles[],int banana,int takeHours){
         
         long hours = 0;
         for(int i=0; i<piles.length; i++)
         {
            hours += piles[i]%banana==0?piles[i]/banana :(piles[i]/banana + 1);
         }

         if(hours<=takeHours)
         return true;

         return false;
    }
    public int minEatingSpeed(int[] piles, int h) {
        int low = 1;
        int high = max(piles);
        int totalBanana = 0;
        while(low<=high)
        {
            int mid = low+(high-low)/2;
            if(calculateEating(piles,mid,h))
            {
                totalBanana = mid;
                high = mid - 1;
            }else
            {
                low = mid + 1;
            }
        }
        return totalBanana;
    }
}
