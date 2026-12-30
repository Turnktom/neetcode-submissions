class Solution {
    public boolean isAnagram(String s, String t) {

        if (s.length() != t.length()){
            return false;
        }

        Map<String, Integer> map = new HashMap<>();
        Map<String, Integer> map2 = new HashMap<>();

        for(int i = 0; i < s.length(); i++){
            if (map.get(s.substring(i, i+1)) != null ) {
                map.put(s.substring(i, i+1), map.get(s.substring(i, i+1)) + 1);
            } else { 
                map.put(s.substring(i, i+1), 1);
            }
        }
        for(int i = 0; i < t.length(); i++){
            if (map2.get(t.substring(i, i+1)) != null ) {
                map2.put(t.substring(i, i+1), map2.get(t.substring(i, i+1)) + 1);
            } else { 
                map2.put(t.substring(i, i+1), 1);
            }
        }
        
        return map.equals(map2);
    }
}
