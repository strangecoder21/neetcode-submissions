class Solution {
    public boolean hasDuplicate(int[] nums) {
        int n=nums.length;
        HashSet<Integer> set=new HashSet<>();
        boolean res=false;
        for(int i:nums){
            if(set.contains(i)) return true;
            else set.add(i);
        }
        return res;
    }
}