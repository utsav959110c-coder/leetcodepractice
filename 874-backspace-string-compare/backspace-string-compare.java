class Solution {
    public boolean backspaceCompare(String s, String t) {
        int i=s.length()-1;
        int j=t.length()-1;
        int scount=0;
        int tcount=0;
        while(i>=0 || j>=0){
            while(i>=0){
                if(s.charAt(i)== '#'){
                    scount++;
                    i--;
                }
                else if(scount>0){
                    scount--;
                    i--;
                }
                else{
                    break;
                }
            }
            while(j>=0){
                if(t.charAt(j)=='#'){
                    tcount++;
                    j--;
                }
                else if(tcount>0){
                    tcount--;
                    j--;
                }
                else{
                    break;
                }
            }

            if(i>=0 && j>=0){
                if(s.charAt(i)!=t.charAt(j)){
                    return false;
                }
            }

            else{
                if(i>=0 || j>=0){
                    return false;
                }
            }
            i--;
            j--;
        }

        return true;
        
    }
}