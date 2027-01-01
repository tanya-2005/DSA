class Solution {

    static class Pair implements Comparable<Pair> {
        int dist;
        int val;

        public Pair(int dist, int val){
            this.dist = dist;
            this.val = val;
        }

        @Override
        public int compareTo(Pair p2){
            if(this.dist == p2.dist){
                return this.val - p2.val;
            } else {
                return this.dist - p2.dist;
            }
        }
    }

    public List<Integer> findClosestElements(int[] arr, int k, int x) {
        PriorityQueue<Pair> pq = new PriorityQueue<>();
        for(int i = 0; i < arr.length; i++){
            int dist = Math.abs(arr[i] - x);
            pq.add(new Pair(dist, arr[i]));
        }

        List<Integer> res = new ArrayList<>();
        for(int i = 0; i < k; i++){
            Pair closest = pq.remove();
            res.add(closest.val);
        }

        Collections.sort(res);
        return res;
    }
}