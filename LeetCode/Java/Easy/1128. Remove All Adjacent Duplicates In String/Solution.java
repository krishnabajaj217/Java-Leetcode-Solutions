class Solution{
    public String removeDuplicates(String s) {
        StringBuilder sb=new StringBuilder(s);
        int i=1;
        while(i<sb.length()) {
            if(sb.charAt(i) == sb.charAt(i - 1)) {
                sb.delete(i-1,i+1);
                if (i>1){
                    i--;
                }
            }else{
                i++;
            }
        }
        return sb.toString();
    }
}