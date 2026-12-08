class Solution {
    public String longestCommonPrefix(String[] strs) {
        if(strs.length == 0) return "";
        StringBuilder res = new StringBuilder();

        for(int i=0; i<strs[0].length(); i++) {
            for(int s=1; s<strs.length; s++) {
                if(i >= strs[s].length() || strs[s].charAt(i) != strs[0].charAt(i)){
                    return res.toString();
                }
            }
            res.append(strs[0].charAt(i));

        }
        return res.toString();
    }
}