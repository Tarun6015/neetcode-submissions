class Solution {
    public int characterReplacement(String s, int k) {
        Map<Character,Integer> hm = new HashMap<>();
        int l=0,r=0,res=0,freq=0;
        while(r<s.length()){
            hm.put(s.charAt(r),hm.getOrDefault(s.charAt(r),0)+1);
            freq = Math.max(freq,hm.get(s.charAt(r)));
            while((r-l+1)-freq>k){
                hm.put(s.charAt(l),hm.get(s.charAt(l))-1);
                l++;
            }
            res = Math.max(res,r-l+1);
            r++;
        }

        return res;
    }
}
