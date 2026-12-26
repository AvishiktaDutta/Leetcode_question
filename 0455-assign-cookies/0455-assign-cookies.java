class Solution {
    public int findContentChildren(int[] g, int[] s) {
        Arrays.sort(g);
        Arrays.sort(s);

        int cookiePointer = 0;
        int childPointer = 0;

        while(childPointer < g.length && cookiePointer < s.length){
            if(s[cookiePointer] >= g[childPointer]){
                childPointer++;
            }
            cookiePointer++;
        }
        return childPointer;
    }
}