class Solution {
    public String reorganizeString(String s) {
        int n = s.length();
        HashMap<Character, Integer> hm = new HashMap<>();
        for(int i=0; i<n; i++){
            char ch = s.charAt(i);
            hm.put(ch, hm.getOrDefault(ch, 0) + 1);
        }

        int max = Integer.MIN_VALUE;
        for (Character k : hm.keySet()) {
            max = Math.max(max, hm.get(k));
        }

        if(max > (n + 1) / 2){
            return "";
        }


        PriorityQueue<Character> pq = new PriorityQueue<>(
            (a, b) -> hm.get(b) - hm.get(a)
        );

        pq.addAll(hm.keySet());

        StringBuilder sb = new StringBuilder();

        while(pq.size() > 1){

            char ch1 = pq.poll();
            char ch2 = pq.poll();

            sb.append(ch1);
            sb.append(ch2);

            hm.put(ch1, hm.get(ch1) - 1);
            hm.put(ch2, hm.get(ch2) - 1);

            if(hm.get(ch1) > 0){
                pq.add(ch1);
            }

            if(hm.get(ch2) > 0){
                pq.add(ch2);
            }
        }

        if(!pq.isEmpty()){
            sb.append(pq.poll());
        }

        return sb.toString();
    }
}