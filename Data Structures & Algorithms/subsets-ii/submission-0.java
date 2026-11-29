class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> res=new ArrayList<>();
        Arrays.sort(nums);
        rec(res,new ArrayList<>(),nums,0);
        return res;
    }
    public void rec(List<List<Integer>> res,List<Integer> list,int[] nums,int idx){
        res.add(new ArrayList<>(list));
        for(int i=idx;i<nums.length;i++){
            if(i>idx && nums[i-1]==nums[i]){
                continue;
            }
            list.add(nums[i]);
            rec(res,list,nums,i+1);
            list.remove(list.size()-1);
        }
    }
}
