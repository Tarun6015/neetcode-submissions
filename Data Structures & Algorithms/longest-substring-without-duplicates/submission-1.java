class Solution {
    public int lengthOfLongestSubstring(String s) {
        int cnt=0;
        for(int i=0;i<s.length();i++){
            int scnt=0;
            Set<Character> hs = new HashSet<>();
            for(int j=i;j<s.length();j++){
                if(hs.contains(s.charAt(j))){
                    break;
                }
                hs.add(s.charAt(j));
                scnt++;
            }
            cnt=Math.max(cnt,scnt);
        }

        return cnt;
    }
}
