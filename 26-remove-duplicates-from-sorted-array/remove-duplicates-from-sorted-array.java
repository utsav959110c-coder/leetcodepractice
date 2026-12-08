class Solution {
    public int removeDuplicates(int[] nums) {
        int[] temp= new int[nums.length];
        int i=0;
        int j=1;
        int k=1;
        temp[0]=nums[0];
        while(j<nums.length){
            if(nums[i]!=nums[j]){
              temp[k]=nums[j];
              i=j;
              k++;
            }
             j++;
        }
        for(int p=0; p<nums.length; p++){
            nums[p]=temp[p];
        }
           return k;
    }
          
}