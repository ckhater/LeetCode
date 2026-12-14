class Solution {
    public int reverse(int x) {
        boolean neg = false;
        int res = 0;
        if(x < 0){
            x *= -1;
            neg = true;
        }
        String str = String.valueOf(x);
        int i = str.length() - 1;
        res = str.charAt(i) - '0';
        while( i > 0){
            if(res > (Integer.MAX_VALUE -  (str.charAt(i -1) - '0'))/10)
                return 0;
            else{
                res =(res *10) +  (str.charAt(i-1) - '0');
                
            }
            i--;
        }
        if(neg)
            res *=-1;
        return res;
    }
}