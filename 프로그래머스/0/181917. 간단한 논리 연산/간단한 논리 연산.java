class Solution {
    public boolean solution(boolean x1, boolean x2, boolean x3, boolean x4) {
        boolean c1 = false;
        boolean c2 = false;
        if (x1 == true || x2 == true) c1 = true;
        if (x3 == true || x4 == true) c2 = true;
        
        return (c1 == true && c2 == true) ? true : false;
    }
}