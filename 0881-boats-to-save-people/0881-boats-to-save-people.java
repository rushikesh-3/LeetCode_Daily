class Solution {
    public int numRescueBoats(int[] people, int limit) {
        Arrays.sort(people);

        int p1=0,p2=people.length-1;
        int cnt=0;
        while(p1<=p2){
            if((people[p2]+people[p1])<=limit){
                p1++;
            }
            p2--;
            cnt++;
        }
        return cnt;
    }
}