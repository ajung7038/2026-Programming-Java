import java.util.List;
import java.util.ArrayList;
import java.lang.Math;

class Solution {
    public int[] solution(int l, int r) {
        List<Integer> lst = new ArrayList<>();
        
        int n = Integer.toString(l).length(); // 자릿수
        
        int num = 5 * (int) Math.pow(10, n-1);
        while (num <= r) {
            if (num >= l) lst.add(num);
            num += 5;
            n = Integer.toString(num/5).length();
            num = change10To2(num/5, n) * 5;
        }
        
        if (!lst.isEmpty()) return lst.stream().mapToInt(Integer::intValue).toArray();
        return new int[]{-1};
    }
    
    public int change10To2(int num, int n) {
        for (int i=0; i<n; i++) {
            String strNum = Integer.toString(num);
            int nNum = strNum.charAt(n-i-1) - '0'; // 자릿수에 맞는 num
            if (nNum > 1) {
                num -= (int) Math.pow(10, i) * 2;
                num += (int) Math.pow(10, i+1);

            }
        }
        return num;
    }
}