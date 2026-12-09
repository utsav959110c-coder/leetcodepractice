
class Solution {
    public String firstPalindrome(String[] words) {

        for(int p=0; p<words.length; p++){
            String current = words[p];
            int i=0;
            int j=current.length()-1;
            boolean isPalindrome = true;

            while(i<j){
                if(current.charAt(i)!=current.charAt(j)){
                    isPalindrome = false;
                    break;
                }
                i++;
                j--;
            }

            if(isPalindrome){
                return current;
            }
        }

        return "";
    }
}
