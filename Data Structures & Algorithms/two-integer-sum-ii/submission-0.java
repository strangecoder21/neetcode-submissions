class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int n=numbers.length;
        HashMap<Integer, Integer> places=new HashMap<>();
        for(int i=0;i<n;i++){
            int num=target-numbers[i];
            if(places.containsKey(num)){
                return new int[] {places.get(num),i+1};
            }
            places.put(numbers[i],i+1);
        }
        return new int[0];
    }
}
