import java.util.List;
import java.util.ArrayList;

class Solution {
    public int[] solution(int n) {
        List<Integer> lst = new ArrayList<>();
        
        lst.add(n);
        
        while(true) {
            if (n == 1) break;
            
            if (n%2 == 0) n /= 2;
            else n = 3*n + 1;
            lst.add(n);
        }
        
        return lst.stream().mapToInt(Integer::intValue).toArray();
    }
}