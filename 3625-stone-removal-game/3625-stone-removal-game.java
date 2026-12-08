class Solution {
    public boolean canAliceWin(int n) {
        int[] a = {10,9,8,7,6,5,4,3,2,1};
        if(n < 10)
            return false;
        for(int i = 0; i < 10; i++){
            n -= a[i];
            // System.out.println(a[]);
            if(i < 10 && n < a[i + 1] && n >= 0 ){
                System.out.println("n == "+n+ "   i==" +i);
                if(i % 2 == 0){
                    return true;
                }
                return false;
            }
        }
        return false;
    }
}
