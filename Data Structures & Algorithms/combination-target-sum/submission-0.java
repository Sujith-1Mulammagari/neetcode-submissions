class Solution {


    // public void com(int sum,List<Integer> l,int target,int i,int j,int[] nums) {
    //     if(sum==target) {
    //         result.add(new ArrayList<>(l));
    //         if(i>0){
    //             sum-=l.get(i);
    //             l.remove(i);
    //             // sum-=nums[]
    //             l.remove(i-1);
    //             sum-=l.get(i-1);
    //             i--;
    //             i--;
                
    //         }
    //         else {
    //             sum-=l.get(i);
    //             l.remove(i);
    //             // sum-=l.get(i);
    //             i--;
    //         }
    //         return;
    //     }
    //     else if(sum>target) {
    //         if(i>0){
    //             sum-=l.get(i);
    //             l.remove(i);
    //             sum-=l.get(i-1);
    //             l.remove(i-1);
    //             // sum-=l.get(i-1);
    //             i--;
    //             i--;
    //         }
    //         else {
    //             sum-=l.get(i);
    //             l.remove(i);
    //             i--;
    //         }
    //         return;
    //     }
    //     for(int k=j;k<nums.length;k++) {
    //         sum+=nums[k];
    //         l.add(nums[k]);
    //         com(sum,l,target,i+1,j,nums);
    //     }
    // }

    List<List<Integer>> result=new ArrayList<>();
    List<Integer> current=new ArrayList<>();
    // int k=1;
    public void fun(int i,int[] nums,int sum,int target) {
        // sum+=nums[i];
        if(sum>target) {
            return;
        }
        if(sum==target) {
            result.add(new ArrayList<>(current));
            return ;
        }
        for(int j=i;j<nums.length;j++) {
            current.add(nums[j]);
            // k++;
            fun(j,nums,sum+nums[j],target);
            current.remove(current.size()-1);
            // k--;
            // sum-=nums[j];
        }

    }
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        // current.add(nums[0]);
        fun(0,nums,0,target);
        return result;
        // List<List<Integer>> result=new ArrayList<>();
        // List<Integer> current=new ArrayList<>();

        // int sum=0;
        // for(int i=0;i<nums.length;i++){
        //     List<Integer> l=new ArrayList<>();
        //     l.add(nums[i]);
        //     int sum=nums[i];
        //     com(sum,l,target,0,i,nums);
        // }
        // return result;

        // int sum=0,i=0;
        // while(i<nums.length) {
        //     sum+=nums[i];
        //     int j=i;
        //     current.add(nums[j]);
        //     // 2 5 6 9
        //     // 2 2 2 2 
        //     // 8
        //     while(j<nums.length)
        //     {
        //         if(sum>target) {
        //             sum-=nums[j];
        //             current.remove(nums[j]);
        //             j++;
        //         }
        //         else if(sum==target) {
        //             result.add(current);
        //             sum-=nums[j];
        //             j++;
        //         }
        //         else {
        //             sum+=nums[j];
        //             current.add(nums[j]);
        //         }
        //     }
        //     i++;
        // }
        // return result;
    }
}
