import java.util.List;
import java.util.ArrayList;

class Solution {
    public int[] solution(int l, int r) {
        List<Integer> lst = new ArrayList<>();
        
        int i=2;
        int num = 5;
        while (num <= r) {
            if (num >= l) lst.add(num);
            num = Integer.parseInt(Integer.toBinaryString(i++)) * 5;
        }
        
        return lst.isEmpty()? new int[]{-1} : lst.stream().mapToInt(Integer::intValue).toArray();
    }
}