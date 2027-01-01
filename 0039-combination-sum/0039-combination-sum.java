
class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {

        List<List<Integer>> result = new ArrayList<>();

        backtrack(result, new ArrayList<>(), candidates, target, 0);

        return result;
    }

    private void backtrack(List<List<Integer>> result,
                           List<Integer> temp,
                           int[] candidates,
                           int remaining,
                           int start) {

        // Target achieved
        if (remaining == 0) {
            result.add(new ArrayList<>(temp));
            return;
        }

        for (int i = start; i < candidates.length; i++) {

            // If number is greater than remaining target
            if (candidates[i] > remaining) {
                continue;
            }

            // Choose
            temp.add(candidates[i]);

            // Explore (i, not i+1, because reuse is allowed)
            backtrack(result, temp, candidates,
                      remaining - candidates[i], i);

            // Undo
            temp.remove(temp.size() - 1);
        }
    }
}
