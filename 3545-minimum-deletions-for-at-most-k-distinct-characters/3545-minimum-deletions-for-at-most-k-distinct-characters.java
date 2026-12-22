class Solution {
    public int minDeletion(String s, int k) {
        HashMap <Character, Integer> map = new HashMap<> ();
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }
        
        ArrayList <Integer> frequency = new ArrayList<>(map.values());
        Collections.sort(frequency);
        int ans = 0;
        for(int i = 0; i<frequency.size() - k; i++ ){
            ans +=frequency.get(i); 
        }
        return ans;
    }
}