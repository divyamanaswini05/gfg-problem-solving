class Solution {
    int majorityElement(int arr[]) {
        // code here
        int value=-1;
        Arrays.sort(arr);
        int count=1;
        for(int i=1;i<arr.length;i++){
            if(arr[i]==arr[i-1]){
                count++;
            }
            else{
                if(count >arr.length/2){
                    value=arr[i-1];
                }
                count=1;
            }
            
        }
        if(count>arr.length/2){
                value=arr[arr.length-1];
        }
        return value;
    }
}