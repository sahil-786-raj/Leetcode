class Solution {
    public int beautySum(String s) {
        int n = s.length();
        int sum = 0;

        for (int i = 0; i < n; i++) {
            HashMap<Character, Integer> hm = new HashMap<>();
            for (int j = i; j < n; j++) {
                char ch = s.charAt(j);
                hm.put(ch, hm.getOrDefault(ch, 0) + 1);

                int max = 0;
                int min = Integer.MAX_VALUE;

                for(Character k : hm.keySet()){
                    max = Math.max(max, hm.get(k));
                    min = Math.min(min, hm.get(k));
                }

                sum += (max - min);
            }
        }

        return sum;
    }
}