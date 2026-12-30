class Solution {

    public void rec(int[] num,boolean[] used,List<Integer> cur) {
        if(cur.size()==num.length) {
            result.add(new ArrayList<>(cur));
            return;
        }
        for(int i=0;i<num.length;i++) {
            if(used[i]) {
                continue;
            }
            used[i]=true;
            cur.add(num[i]);
            rec(num,used,cur);
            used[i]=false;
            cur.remove(cur.size()-1);
        }
    }

    List<List<Integer>> result=new ArrayList<>();

    public List<List<Integer>> permute(int[] num) {
        boolean[] used=new boolean[num.length];
        List<Integer> cur=new ArrayList<>();
        rec(num,used,cur);
        return result;
    }


    // public void rec(List<Integer> nums,List<Integer> curr) {
    //     // nums.remove(j);
    //     if(nums.isEmpty()) {
    //         result.add(new ArrayList<>(curr));
    //         return;
    //     }
    //     for(int i=0;i<nums.size();i++) {
    //         curr.add(nums.get(i));
    //         nums.remove(i);
    //         rec(new ArrayList<>(nums),curr);
    //         curr.remove(curr.size()-1);
    //     }
    // }



    // public void per() {
    //     for(int i=0;i<j;i++) {}
    //     for(int i=j+1;i<n;i++) {}
    // }
    // HashSet<Integer> set=new HashSet<>();
    // List<List<Integer>> result=new ArrayList<>();
    // public List<List<Integer>> permute(int[] num) {
    //     List<Integer> nums=new ArrayList<>(num);
    //     rec(nums,curr);
        // for(int i=0;i<nums.size();i++) {
        //     rec(i,nums,curr);
        // }
        // List<List<Integer>> result=new ArrayList<>();
        // int n=nums.length;
        // for(int i=0;i<n;i++) {
        //     // HashSet<Integer> set=new HashSet<>();
        //     set={};
        // }
    // }
}
