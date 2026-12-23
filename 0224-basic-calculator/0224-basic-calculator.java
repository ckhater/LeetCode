class Solution {
    public int calculate(String s) {
        int len = s.length();
        char c ;
        Stack<Integer> stc = new Stack<>();
        StringBuilder num = new StringBuilder("");
        int r = 0,o = 0;
        for(int i = 0; i < len;i++){
            c = s.charAt(i);
            if(c == ' ')
                continue;
            else if(c == '+')
                o = 1;
            else if(c == '-')
                o = 2;
            else if( c == '('){
                stc.push(r);
                if(o == 2)
                    stc.push(-1);
                else
                    stc.push(1);
                o = 0; r = 0;

            }else if( c == ')'){
                r  *= stc.pop();
                r += stc.pop();

            }else{
                num.append(c);
                if(i < len -1 &&(s.charAt(i+1) < '0' || s.charAt(i+1) > '9')){
                    if(o == 2)
                        num.insert(0,'-');
                    r += Integer.parseInt(num.toString());
                    num.setLength(0);
                    o =0;
                }
                else if(i == len -1){
                    if(o == 2)
                        num.insert(0,'-');
                    r += Integer.parseInt(num.toString());
                    num.setLength(0);
                    o =0;

                }

            }

        }
        return r;
    }
}