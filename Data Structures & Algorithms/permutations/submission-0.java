class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> res=new ArrayList<>();
        rec(new boolean[nums.length],res,new ArrayList<>(),nums);
        return res;
    }
    public void rec(boolean[] flag,List<List<Integer>> res,List<Integer> list,int[] nums){
        if(list.size()==nums.length){
            res.add(new ArrayList<>(list));
            return;
        }
        for(int i=0;i<nums.length;i++){
            if(!flag[i]){
                flag[i]=true;
                list.add(nums[i]);
                rec(flag,res,list,nums);
                list.remove(list.size()-1);
                flag[i]=false;
            }
        }
    }
}
