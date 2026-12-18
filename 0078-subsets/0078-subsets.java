class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>>res=new ArrayList<>();
        List<Integer>curr=new ArrayList<>();
        subset(0,nums,curr,res);
        return res;
    }

    public void subset(int index,int [] nums,List<Integer>curr,List<List<Integer>>res){
        if(index==nums.length){
            res.add(new ArrayList<>(curr));
            return;
        }
        subset(index+1,nums,curr,res);
        curr.add(nums[index]);
        subset(index+1,nums,curr,res);
        curr.remove(curr.size()-1);       
    }
}