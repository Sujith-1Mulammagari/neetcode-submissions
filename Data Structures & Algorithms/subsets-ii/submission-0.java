class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> result=new ArrayList<>();
        HashSet<List<Integer>> set=new HashSet<>();
        Arrays.sort(nums);
        result.add(new ArrayList<>());
        for(int i:nums) {
            // for(List<Integer> j:result){
            int n=result.size();
            for(int j=0;j<n;j++){
                List<Integer> j1=new ArrayList<>(result.get(j));
                j1.add(i);
                if(set.contains(j1)) {
                    continue;
                }
                result.add(j1);
                set.add(j1);
            }
        }
        // for(List<Integer> i:set) {}
        return result;
    }
}
