class Solution {
    public int[] sortedSquares(int[] nums) {
        int[] temp= new int[nums.length];
        int i=0;
        while(i<nums.length){
            temp[i]=nums[i]*nums[i];
            i++;
        }
        int[] arr = new int[temp.length];
        int m=0;
        int n=temp.length-1;
        int k=temp.length-1;
        while(m<=n){
            if(temp[m]>temp[n]){
                arr[k]=temp[m];
                m++;
            }
            else{
                arr[k]=temp[n];
                n--;
            }
            k--;
        }
        return arr;
        
    }
}