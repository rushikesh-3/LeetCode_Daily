class Solution {
    public int findTheWinner(int n, int k) {
        Queue<Integer> q=new LinkedList<>();

        for(int i=0;i<n;i++) q.add(i+1);

        for(int i=0;i<n-1;i++){

            for(int j=1;j<k;j++){
                q.add(q.poll());
            }
            q.poll();
        }
        return q.poll();
    }
}