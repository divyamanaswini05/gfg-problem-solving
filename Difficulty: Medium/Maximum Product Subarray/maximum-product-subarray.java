class Solution {
    int maxProduct(int[] arr) {
        // code here
        int prefixsum=1;
        int suffixsum=1;
        int ans=Integer.MIN_VALUE;
        int n =arr.length;
        for(int i=0;i<arr.length;i++){
            if(prefixsum==0){
                prefixsum=1;
            }
            if(suffixsum==0){
                suffixsum=1;
            }
            prefixsum*=arr[i];
            suffixsum*=arr[n-i-1];
            
            ans=Math.max(ans, Math.max(prefixsum, suffixsum));
        }
        return ans;
    }
}