class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int temp[]= new int[m+n];
        int i=0;
        int j=0;
        int p=0;
        while(j<n && i<m){
            if(nums1[i]<=nums2[j]){
                temp[p]=nums1[i];
                i++;
                p++;
            }
            else{
                temp[p]=nums2[j];
                j++;
                p++;
            }
        }
         while(i<m){
            temp[p]=nums1[i];
                i++;
                p++;
         }

         while(j<n){
            temp[p]=nums2[j];
                j++;
                p++;
         }
        
        
         for(int k=0; k<m+n; k++){
                nums1[k]=temp[k];
            }

    }
}