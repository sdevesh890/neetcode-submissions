class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int low = 0;   
        int high = 0;  

        for (int w : weights) {
            low = Math.max(low, w);
            high += w;
        }

        while (low < high) {
            int mid = low + (high - low) / 2;

            if (canShip(weights, mid, days)) {
                high = mid;      
            } else {
                low = mid + 1;   
            }
        }

        return low;
    }

    private boolean canShip(int[] weights, int capacity, int days) {
        int daysUsed = 1;
        int currentLoad = 0;

        for (int w : weights) {
            if (currentLoad + w > capacity) {
                daysUsed++;
                currentLoad = 0;
            }
            currentLoad += w;
        }

        return daysUsed <= days;
    }
}