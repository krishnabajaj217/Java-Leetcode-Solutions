// TC;O(M2+N)
//  class Solution {
//     public boolean isPrefixString(String s, String[] words) {
//         if(s.charAt(0)!=words[0].charAt(0)){
//             return false;
//         }
//         String prefix="";
//         boolean isformed=false;
//         for(int i=0;i<words.length;i++){
//             prefix+=words[i];
//             if(prefix.equals(s)){
//                 return true;
//             }
//         }
//         // if(!isformed){
//         //     return false;
//         // }
//         return isformed;
//     }
// }
// TC O(M+N)    sc same for both o(m)
class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder prefix = new StringBuilder();
        for (int i = 0; i < words.length; i++) {
            prefix.append(words[i]);
            if (prefix.length()>s.length()) {
                return false;
            }
            if(prefix.length()==s.length()) {
                return prefix.toString().equals(s);
            }
        }
        return false;
    }
}