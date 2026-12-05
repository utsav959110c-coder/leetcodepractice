class Solution {
    public void reverseString(char[] s) {
        int i=s.length-1;
        for(int j=0; j<s.length/2; j++){
            char temp= s[i];
            s[i]=s[j];
            s[j]=temp;
            i--;
        }
        
    }
}