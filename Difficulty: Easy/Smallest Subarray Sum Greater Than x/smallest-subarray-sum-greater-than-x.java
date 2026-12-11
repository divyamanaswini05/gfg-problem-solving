class Solution {
    public int smallestSubWithSum(int[] arr, int x) {
        // code here
        int n=arr.length;
        int left=0;
        int sum=0;
        int min=Integer.MAX_VALUE;
        for(int right=0;right<n;right++){
            sum+=arr[right];
            while(sum>x){
                min=Math.min(min,right-left+1);
                sum-=arr[left];
                left++;
            }
        }
        return min==Integer.MAX_VALUE?0:min;
    }
}