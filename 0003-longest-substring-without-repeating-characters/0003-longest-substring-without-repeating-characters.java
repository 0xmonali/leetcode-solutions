class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashSet <Character> set = new HashSet<>();
        int left = 0;
        int right = 0;
        int ans = 0;
        for(right = 0; right<s.length(); right ++){
            while(set.contains(s.charAt(right))){
                set.remove(s.charAt(left));
                left ++;
            }
            set.add(s.charAt(right));
            //ans = right - left + 1; overwrites the previous maximum 
            ans = Math.max(ans,right - left + 1);
        }
        return ans;
    }
}