class Solution {
    public List<List<String>> partition(String s) {
        List<List<String>> res=new ArrayList<>();
        if(s.length()==0){
            return res;
        }
        pallindrome(s,0,res,new ArrayList<>());
        return res;
    }
    public void pallindrome(String s,int idx,List<List<String>> res,List<String> list){
        if(idx==s.length()){
            res.add(new ArrayList<>(list));
            return ;
        }
        String curr="";
        for(int i=idx;i<s.length();i++){
            curr+=Character.toString(s.charAt(i));
            if(check(curr)){
                list.add(curr);
                pallindrome(s,i+1,res,list);
                list.remove(list.size()-1);
            }
        }
    }
    public boolean check(String str){
        StringBuilder sb=new StringBuilder(str);
        sb.reverse();
        String curr=sb.toString();
        return str.equals(curr);
    }
}
