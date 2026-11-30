class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> res=new ArrayList<>();
        generate(res,"",0,0,n);
        return res;
    }
    public void generate(List<String> res,String str,int open,int close,int n){
        if(close>open){
            return;
        }
        if(open==n && close==n){
            res.add(str);
        }
        if(open<n){
            generate(res,str+"(",open+1,close,n);
        }
        if(close<open){
            generate(res,str+")",open,close+1,n);
        }
    }
}
