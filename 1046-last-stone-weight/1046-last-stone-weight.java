class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> pq = new PriorityQueue<>(Comparator.reverseOrder());
        for(int i = 0; i < stones.length; i++){
            pq.add(stones[i]);
        }

        while(pq.size() > 1){
            int x = pq.remove();
            int y = pq.remove();
            if(x != y) pq.add(x - y);
        }

        if(pq.isEmpty()){
            return 0;
        } else {
            return pq.peek();
        }
    }
}