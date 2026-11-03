import java.lang.Math;

class Solution {
    public int solution(int[][] signals) {
        
        int size = signals.length;
        int[] sigSize = new int[size];
        int[] start = new int[size];
        int[] end = new int[size];
        
        // 시그널 사이즈 입력
        int totalSigSize=1;
        for (int i=0; i<size; i++) {
            sigSize[i] = signals[i][0] + signals[i][1] + signals[i][2];
            totalSigSize *= sigSize[i];
        }
        
        // 시간 초기화
        for (int i=0; i<size; i++) {
            start[i] = signals[i][0]+1;
            end[i] = signals[i][1] == 1 ? start[i] : start[i] + signals[i][1];
        }
        
        int time = 0;
        boolean yellow;
        while (time <= totalSigSize) {
            time++;
            yellow = true;
            for (int i=0; i<size; i++) {
                int current = time%sigSize[i];
                if ( (current <= signals[i][0]) || (current > signals[i][0] + signals[i][1]) )
                    yellow = false;
            }
            
            if (yellow) return time;
        }
        return -1;
    }
}