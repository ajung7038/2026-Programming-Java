class Solution {
    public int[] solution(int[] arr, int[][] queries) {
        // 쿼리를 돌며 i가 k의 배수이면 arr[i]++ => 이후 arr return

        for (int i=0; i<queries.length; i++) {
            int s = queries[i][0];
            int e = queries[i][1];
            int k = queries[i][2];
            
            for (int j=s; j<e+1; j++) {
                if (j % k == 0) arr[j]++;
            }
        }
        
        return arr;
    }
}