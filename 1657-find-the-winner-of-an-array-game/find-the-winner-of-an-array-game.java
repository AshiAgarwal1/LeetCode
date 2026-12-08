class Solution {
    public int getWinner(int[] arr, int k) {
        int winner=0;
        int wins=0;
        int n=arr.length;
        for(int i=1;i<n;i++){
            if(arr[i]>arr[winner]){
                winner=i;
                wins=1;
            }
            else{
                wins++;
            }
            if(wins==k){
                return arr[winner];
            }
        }
        return arr[winner];
    }
}