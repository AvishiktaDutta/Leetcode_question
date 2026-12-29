class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> resultList = new ArrayList<>();
        Backtrack(resultList, new ArrayList<>(), nums, 0);
            return resultList;
        }
        private void Backtrack(List<List<Integer>> resultSets, List<Integer> tempSet, int nums[], int start){
            resultSets.add(new ArrayList<>(tempSet));
            for(int i = start; i<nums.length; i++){
                tempSet.add(nums[i]);

                Backtrack(resultSets, tempSet, nums, i+1);

                tempSet.remove(tempSet.size() -1);
            }
        }
}