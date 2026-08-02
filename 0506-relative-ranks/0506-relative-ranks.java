class Solution {
    public String[] findRelativeRanks(int[] score) {
        int n=score.length;
        PriorityQueue<Integer> p=new PriorityQueue<>(Collections.reverseOrder());
        int max=0;
        for(int i:score){
            p.offer(i);
            max=Math.max(max,i);
        }

        int[] arr=new int[max+1];
        for(int i=0;i<n;i++){
            arr[p.poll()]=i+1;
        }

        String[] ans=new String[n];
        
        for(int j=0;j<n;j++){
            int nu=arr[score[j]];
            if(nu==1){
                ans[j]="Gold Medal";
            }else if(nu==2){
                ans[j]="Silver Medal";
            }else if(nu==3){
                ans[j]="Bronze Medal";
            }else if(nu!=0){
                ans[j] = Integer.toString(nu);
            }
        }
        return ans;
    }
}