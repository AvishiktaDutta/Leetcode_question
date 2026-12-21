class Solution {
    private String getFrequencyString(String str) {
        int[] freq = new int[26];
        for (int i = 0; i < str.length(); i++) {
            freq[str.charAt(i) - 'a']++;
        }

        StringBuilder sb = new StringBuilder();
        for (int count : freq) {
            sb.append('#').append(count);
        }
        return sb.toString();
    }
    public List<List<String>> groupAnagrams(String[] strs) {
        if(strs == null || strs.length == 0){
            return new ArrayList<>();
        }
            Map<String, List<String>> frequencyStringMap = new HashMap<>();

            for(String str : strs){
                String frequencyString = getFrequencyString(str);
                if(frequencyStringMap.containsKey(frequencyString)){
                    frequencyStringMap.get(frequencyString).add(str);
                }
                else{
                    List<String> strList = new ArrayList<>();
                    strList.add(str);
                    frequencyStringMap.put(frequencyString, strList);
                }
             }
            return new ArrayList<>(frequencyStringMap.values());
    }
}