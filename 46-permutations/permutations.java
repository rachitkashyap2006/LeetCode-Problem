class Solution {

    static void solve(int[] nums,List<List<Integer>> ans,int index){
        if(index>=nums.length){

            List<Integer> output = new ArrayList<>();
            for(int i =0; i<nums.length; i++){
                output.add(nums[i]);
            }
            ans.add(output);
            return;
        }
        // Har element ko current index par place karenge
        for (int i = index; i < nums.length; i++) {

            // Swap
            int temp = nums[index];
            nums[index] = nums[i];
            nums[i] = temp;

            // Recursive call
            solve(nums, ans, index + 1);

            // Backtracking (original array restore)
            temp = nums[index];
            nums[index] = nums[i];
            nums[i] = temp;
        }
    }

    public List<List<Integer>> permute(int[] nums) {

        
        List<List<Integer>> ans = new ArrayList<>();
        

        solve(nums, ans, 0);

        return ans;

        
    }
}