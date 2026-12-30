class Solution {
    public void check(int j,int[] nums) {
        result.add(new ArrayList<>(curr));
        for(int i=j;i<nums.length;i++) {
            if(i>j && nums[i]==nums[i-1]) {
                continue;
                // curr.add()
            }
            curr.add(nums[i]);
            check(i+1,nums);
            curr.remove(curr.size()-1);
        }
    }
    List<List<Integer>> result=new ArrayList<>();
    List<Integer> curr=new ArrayList<>();
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        // List<List<Integer>> result=new ArrayList<>();
        // HashSet<List<Integer>> set=new HashSet<>();
        Arrays.sort(nums);
        check(0,nums);
        // result.add(new ArrayList<>());
        // for(int i:nums) {
        //     // for(List<Integer> j:result){
        //     int n=result.size();
        //     for(int j=0;j<n;j++){
        //         List<Integer> j1=new ArrayList<>(result.get(j));
        //         j1.add(i);
        //         if(set.contains(j1)) {
        //             continue;
        //         }
        //         result.add(j1);
        //         set.add(j1);
        //     }
        // }
        // for(List<Integer> i:set) {}
        return result;
    }
}
