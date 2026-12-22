class Solution {
public:
    string convert(string s, int numRows) {
        string str[numRows];
        string res;
        int z = 0;
        int m = 0;

    int j  = 0;
    if(numRows == 1)
        return s;
    while(j < s.length()){
        m = z % (numRows - 1);
        if(m == 0){
            for(int i =  0; i < numRows && s[j];i++){
                str[i].push_back(s[j]);
                // cout<<str[i]<<" i== "<<i<<endl;
                j++;
            }
        }
        else{
            for(int i =  0; i < numRows && s[j];i++){
                if(i == (numRows - m - 1) ){
                    str[i].push_back(s[j]);
                    j++;
                }
                else
                    str[i].push_back('$');
            }

        }
        z++;
        }
        for(int i = 0; i < numRows;i++){
            str[i].erase(
        std::remove(str[i].begin(), str[i].end(), '$'),
        str[i].end());
        res += str[i];
        }
        return res;
        
    }
};