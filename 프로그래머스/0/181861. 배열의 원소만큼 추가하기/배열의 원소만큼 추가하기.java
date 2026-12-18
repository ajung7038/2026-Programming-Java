import java.util.ArrayList;
import java.util.List;

class Solution {
    public int[] solution(int[] arr) {
        List<Integer> lst = new ArrayList<>();
        
        for (int a : arr) {
            for (int i=0; i<a; i++) {
                lst.add(a);
            }
        }
        
        return lst.stream()
            .mapToInt(Integer::intValue)
            .toArray();
    }
}