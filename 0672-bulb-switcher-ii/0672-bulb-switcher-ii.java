class Solution {
    public int flipLights(int n, int presses) {
        if(presses == 0)
            return 1;
        if(n == 1)
            return 2;
        if(n == 2 && presses == 1)
            return 3;
        if((n >= 3 && presses == 1) || n == 2)
            return 4;
        if(presses == 2 && n >= 3)
            return 7;
        if(n >= 3 && presses >= 3)
            return 8;
        return 8;
    }
}