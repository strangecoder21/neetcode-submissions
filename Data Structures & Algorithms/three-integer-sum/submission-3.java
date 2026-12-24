class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        int n=nums.length;
        Arrays.sort(nums);
        Set<List<Integer>> res=new HashSet<>();
        for(int i=0;i<n-2;i++){
            int right=n-1;
            int left=i+1;
            while(left<right){
                int sum=nums[left]+nums[right]+nums[i];
                if(sum==0){ res.add(Arrays.asList(nums[i],nums[left],nums[right]));
                left++;
                right--;}
                else if(sum<0) left++;
                else right--;
            }
        }
        return new ArrayList<>(res);
    }
}
