class Solution {

    List<List<Integer>> result=new ArrayList<>();
    // HashSet<List<Integer>> result=new HashSet<>();
    List<Integer> cur=new ArrayList<>();
    
    public void check(int i,int sum,int[] can,int target) {
        
        if(sum==target) {
            result.add(new ArrayList<>(cur));
            return;
        }
        
        if(sum>target) {
            return;
        }
        
        for(int j=i;j<can.length;j++) {
            if(j>i && can[j]==can[j-1]) {
                continue;
            }
            cur.add(can[j]);
            check(j+1,sum+can[j],can,target);
            cur.remove(cur.size()-1);
        }
    }

    public List<List<Integer>> combinationSum2(int[] can, int target) {
        Arrays.sort(can);
        // 1 2 2 4 5 6 9
        check(0,0,can,target);
        // for(List<Integer> i:result) {
        //     result2.add(i);
        // }
        return result;
    }
}
