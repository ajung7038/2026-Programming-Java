import java.util.Map;
import java.util.HashMap;
import java.lang.Math;

class Solution {
    public static int p = 0;
    public static int q = 0;
    public static int r = 0;
    public static boolean equalThree = false;
    public static boolean flag = false;
    
    public int solution(int a, int b, int c, int d) {
        Map<Integer, Integer> map = new HashMap<>();
        
        map.put(a, 1);
        map.put(b, map.getOrDefault(b, 0)+1);
        map.put(c, map.getOrDefault(c, 0)+1);
        map.put(d, map.getOrDefault(d, 0)+1);
        
        if (map.size() == 1) {
            return 1111 * a;
        } else if (map.size() == 2) {
            map.forEach ((k, v) -> {
                if (v == 3 || v == 2) p = k;
            });
            
            map.remove(p);
            
            map.forEach ((k, v) -> {
                if (v == 1) equalThree = true;
                q = k;
            });
            return equalThree ? (10*p+q) * (10*p+q) : (p+q) * Math.abs(p-q);
            
        } else if (map.size() == 3) {
            map.forEach ((k, v) -> {
                if (v == 2) p = k;
            });
            map.remove(p);
            
            map.forEach ((k, v) -> {
                if (!flag) {
                    q = k;
                    flag = true;
                }
                else r = k;
            });
            return q*r;
        } else {
            int min = a;
            if (b < min) min = b;
            if (c < min) min = c;
            if (d < min) min = d;
            return min;
        }
    }
}