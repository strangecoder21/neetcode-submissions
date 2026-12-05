class Solution {
    public boolean isPalindrome(String s2) {
        String s = s2.toLowerCase();
        char[] arr=s.toCharArray();
        int i=0,n=arr.length-1;
       
        while(i<n){
            while (i < n && !Character.isLetterOrDigit(arr[i])) i++;
            while (i < n && !Character.isLetterOrDigit(arr[n])) n--;
            if(arr[i]!=arr[n]){
                return false;
            }else{ i++;n--;}
        }
        return true;
    }
}
