class Solution {
    public List<String> summaryRanges(int[] nums) {
        List<String> ans=new ArrayList<>();
        int i=0,j=0;
        while(j<nums.length){
            while(j+1<nums.length && nums[j+1]==nums[j]+1) j++;
        
        if(i==j)//single ele 
        ans.add(""+nums[i]);
        else ans.add(nums[i]+"->"+nums[j]);
        j++;
        i=j;
        }
        return ans;
    }
}