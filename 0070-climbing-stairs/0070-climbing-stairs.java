import java.util.Vector;

class Solution {
    public int climbStairs(int n) {
        Vector<Integer> vc = new Vector<>();
        vc.add(0);vc.add(1);vc.add(2);vc.add(3);
        for(int i  = 4; i <= n; i++ ){
            vc.add(vc.get(i-1) + vc.get(i-2));
        }
        return vc.get(n);
    }
}