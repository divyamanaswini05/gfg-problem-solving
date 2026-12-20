class Solution {
    public static int[] productExceptSelf(int arr[]) {
        // code here
        int n = arr.length;
        int[] res = new int[n];
        res[0] = 1;
        for(int i = 1; i < n; i++){
            res[i] = res[i - 1] * arr[i - 1];
        }
        int rightProduct = 1;
        for(int r = n - 1;r>=0;r--){
            res[r] = res[r]*rightProduct;
            rightProduct *= arr[r];
        }
        return res;
    }
}
