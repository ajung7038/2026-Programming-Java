import java.util.List;
import java.util.ArrayList;

class Solution {
    public int[] solution(int l, int r) {
        List<Integer> lst = new ArrayList<>();
        for (int i=l; i<=r; i++) {
            String str = Integer.toString(i);
            boolean flag = true;
            for (int j=0; j<str.length(); j++) {
                if (str.charAt(j)-'0' != 0 && str.charAt(j)-'0' != 5) {
                    flag = false;
                    break;
                }
            }
            if (flag==true) lst.add(Integer.parseInt(str));
        }
        
        return lst.isEmpty()? new int[]{-1} : lst.stream().mapToInt(Integer::intValue).toArray();
    }
}