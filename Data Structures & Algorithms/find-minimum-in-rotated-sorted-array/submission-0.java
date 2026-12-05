class Solution {
    public int findMin(int[] nums) {
        int n=nums.length;
        int l=0,right=n-1;
        while(l<right){
            int md=l+(right-l)/2;
            if(nums[md]>nums[right]){
                l=md+1;
            }else{
                right=md;
            }
        }
        return nums[l];
    }
}
