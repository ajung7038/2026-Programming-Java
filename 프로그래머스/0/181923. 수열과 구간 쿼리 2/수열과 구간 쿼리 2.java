import java.util.Arrays;

class Solution {
    
    static int[] array;
    public int[] solution(int[] arr, int[][] queries) {
        int[] answer = new int[queries.length];
                
        for (int i=0; i<queries.length; i++) {
            
            array = Arrays.copyOfRange(arr, queries[i][0], queries[i][1]+1); // 복제 - O(n)
            Arrays.sort(array); // 정렬 - O(logn)
            
            // k가 마지막 원소보다 크면 종료
            if (array[array.length-1] <= queries[i][2]) {
                answer[i] = -1;
            } // 만약 k가 가장 작다면
            else if (array[0] > queries[i][2]) answer[i] = array[0];
            // 탐색
            else answer[i] = findNum(queries[i][2]);
            
        }
        
        return answer;
    }
    
    // k: 찾고자 하는 num
    private int findNum(int k) {
        
        int j=array.length-1;
        
        while (array[j] > k) {
            if (j < 0) return -1;
            j--;
        }
        return array[j+1];
    }
}