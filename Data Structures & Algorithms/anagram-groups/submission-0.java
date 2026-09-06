class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> hm=new HashMap<>();
        for(String s:strs) {
            char[] ch=s.toCharArray();
            Arrays.sort(ch);
            String key=String.valueOf(ch);
            if(!hm.containsKey(key)){
                hm.put(key, new ArrayList<>());
            }
            hm.get(key).add(s);
        }
        List<List<String>> result=new ArrayList<>();
        for(String key:hm.keySet()){
            result.add(new ArrayList<>(hm.get(key)));
        }
        return result;
    }
}
