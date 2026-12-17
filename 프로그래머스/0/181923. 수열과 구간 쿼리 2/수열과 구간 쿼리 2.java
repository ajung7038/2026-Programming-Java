import java.util.Arrays;
import java.lang.Math;

class Solution {
    public int[] solution(int[] arr, int[][] queries) {
        int[] answer = new int[queries.length];
        Arrays.fill(answer, -1);
        
        for (int i=0; i<queries.length; i++) {
            int k=queries[i][2];
            
            for (int j=queries[i][0]; j<queries[i][1]+1; j++) {
                if (arr[j] > k) {
                    answer[i] = (answer[i] == -1) ? arr[j] : Math.min(answer[i], arr[j]);
                }
            }
        }
        
        return answer;
    }
}