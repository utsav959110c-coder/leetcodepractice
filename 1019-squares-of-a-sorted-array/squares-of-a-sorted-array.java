class Solution {
    public int[] sortedSquares(int[] nums) {
        int[] temp= new int[nums.length];
        int i=0;
        while(i<nums.length){
            temp[i]=nums[i]*nums[i];
            i++;
        }
        Arrays.sort(temp);
        return temp;
    }
}