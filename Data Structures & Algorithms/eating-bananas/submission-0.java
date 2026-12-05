class Solution {
    public int minEatingSpeed(int[] a, int h) {
        int left = 1;
        int right = (int) 1e9;
      
        // Binary search to find the minimum eating speed
        while (left < right) {
            // Calculate middle speed
            int mid = (left + right) /2;  // Equivalent to (left + right) / 2
          
            // Calculate total hours needed at current speed
            int totalHours = 0;
            for (int pile : a) {
                // Calculate hours to eat current pile (ceiling division)
                // (pile + mid - 1) / mid is equivalent to Math.ceil(pile / mid)
                totalHours += (pile + mid - 1) / mid;
            }
          
            // Check if current speed is valid
            if (totalHours <= h) {
                // Current speed works, try to find a smaller speed
                right = mid;
            } else {
                // Current speed is too slow, need to increase speed
                left = mid + 1;
            }
        }
      
        // Return the minimum valid eating speed
        return left;

    }
}
