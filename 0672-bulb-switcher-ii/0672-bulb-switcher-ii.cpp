class Solution {
public:

array<int,4> createBits(int n){
    array<int,4> b = {};
    b[0] = (1<<n)-1;
    int bit ;
    for(int i = 0; i < n; i++){
        bit  = (1 << i);
        if ((i + 1) % 2 == 0)
            b[1] |= bit;
        if ((i + 1) % 2 == 1)
            b[2] |= bit;
        if ((i + 1) % 3 == 1)
            b[3] |= bit;
    }
    return b;
}

    int flipLights(int n, int presses) {

        if(n > 5)
            n = 5;
        int state = (1 << n) -1;
        unordered_set<int> res;
        

        if(presses == 0)
            return 1;
        array<int,4> mask = createBits(n);
        res.insert(state^mask[0]);
        for(int i = 0; i < presses;i++){
            for(int x : res){
                for(int k = 0; k< 4;k++){
                    x ^=mask[k];
                res.insert(x);
            }
        }
    }
        return res.size();    
    }
};