class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()) return false;
        Map<Character, Integer> map = new HashMap<>();
        for(int i=0; i<s.length(); i++) {
            if(map.containsKey(s.charAt(i))){
                int count = map.get(s.charAt(i));
                map.put(s.charAt(i), count+1);
            } else{
                map.put(s.charAt(i), 1);
            }
        }

        for(int i=0; i<t.length(); i++) {
            if(!map.containsKey(t.charAt(i))) return false;
            else{
                int count = map.get(t.charAt(i));
                if(count == 1) map.remove(t.charAt(i));
                else map.put(t.charAt(i), count-1);
            }
        }

        if(map.isEmpty()) return true;
        return false;
    }
}
