class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashMap<Character, Integer> hm = new HashMap<>();
        int n=s.length(),l=0,r=0,len=0;

        while(r<n){
            if(hm.containsKey(s.charAt(r))) 
            l = Math.max(l,hm.get(s.charAt(r))+1);

            hm.put(s.charAt(r),r);
            len = Math.max(len,r-l+1);
            r++;
        }

        return len;
    }
}
