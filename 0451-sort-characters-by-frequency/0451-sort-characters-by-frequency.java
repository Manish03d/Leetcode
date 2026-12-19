class Solution {
    public String frequencySort(String s) {
        HashMap<Character,Integer>map=new HashMap<>();
        for(char ch:s.toCharArray()){
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        List<Character> chars = new ArrayList<>(map.keySet());
        chars.sort((a,b)-> map.get(b) - map.get(a));

        StringBuilder sb=new StringBuilder();

        for(char key:chars){
            int count = map.get(key);
            for (int i = 0; i < count; i++) {
                sb.append(key);
            }
        }
        return sb.toString();
    }
}