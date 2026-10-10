class Solution {
    public boolean canPlaceFlowers(int[] flowerbed, int n) {
        
        int m = flowerbed.length;
        int cnt=0;
        for ( int i = 0 ; i < m ; i++ ){
            if ( flowerbed[i] == 0 && ( i == m-1 || flowerbed[i+1] == 0 ) && ( i == 0 || flowerbed[i-1] == 0 )){
                cnt++;
                flowerbed[i]=1;
                i++;
            }
        }

        return cnt>=n;
    }
}