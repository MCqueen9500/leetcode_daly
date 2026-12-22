class Solution {

    public List<List<Integer>> helper(List<List<Integer>> ans,List<Integer> sub,int[] nums){
        int siz = nums.length;
        if(siz == 0){
            List<Integer> temp = new ArrayList<>(sub);
            temp.sort((a, b) -> a - b); 
            if(!ans.contains(temp)){
                ans.add(temp);
            }
            return ans;
        }
        int num[] = new int[siz - 1];
        for(int i = 1;i<siz;i++){
            num[i-1] = nums[i];
        }

        
        helper(ans,sub,num);
        sub.add(nums[0]);
        helper(ans,sub,num);
        sub.remove(sub.size() - 1);

        return ans;
    }
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> sub = new ArrayList<>();
        return helper(ans,sub,nums);
    }
}