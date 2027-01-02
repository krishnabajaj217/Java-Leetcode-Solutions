class Solution {
    public int secondHighest(String s){
        int max1=Integer.MIN_VALUE;
         int max2=Integer.MIN_VALUE;
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            if(Character.isDigit(c)){
                int num=c-'0';
                if(num>max1){
                    max2=max1;
                    max1=num;
                }
                  else if(num>max2&&num<max1) {
                    max2=num;
                }
            }
        }
        return max2==Integer.MIN_VALUE?-1:max2;
    }
}