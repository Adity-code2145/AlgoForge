class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character, Integer> map = new HashMap<>();
        for (char ch : s.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }
        List<Integer> freq = new ArrayList<>(map.values());
        Collections.sort(freq);

        int distinct = freq.size();
        int ans = 0;
        int remove = distinct - k;

        for (int i = 0; i < remove; i++) {
            ans += freq.get(i);
        }

        return ans;
    }
}
