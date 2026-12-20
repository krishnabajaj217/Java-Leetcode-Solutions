
import java.util.*;

class Solution {
    public int calPoints(String[] operations) {
        int sum = 0;
        ArrayList<Integer> arr = new ArrayList<>();
        for(int i=0;i<operations.length;i++){
            String c=operations[i];
            if(c.equals("C")) {
                arr.remove(arr.size()-1);
            }
            else if(c.equals("D")) {
                arr.add(2 * arr.get(arr.size()-1));
            }
            else if(c.equals("+")) {
                arr.add(arr.get(arr.size()-1)+arr.get(arr.size()-2));
            }
            else{
                arr.add(Integer.parseInt(c));
            }
        }
        for(int i=0;i<arr.size();i++) {
            sum += arr.get(i);
        }
        return sum;
    }
}
