class Solution {
    public int solution(int[] num_list) {
        int count = 0;
        boolean flag = false;
        for (int num : num_list) {
            if (num < 0) {
                flag = true;
                return count;
            }
            count++;
        }
        
        return flag ? count : -1;
    }
}