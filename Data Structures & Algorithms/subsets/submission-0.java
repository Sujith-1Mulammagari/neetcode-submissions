class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result=new ArrayList<>();
        result.add(new ArrayList<>());
        for(int i:nums) {
            // for(List<Integer> j:result){
            int n=result.size();
            for(int j=0;j<n;j++){
                List<Integer> j1=new ArrayList<>(result.get(j));
                j1.add(i);
                result.add(j1);
            }
        }
        return result;
    }
}
