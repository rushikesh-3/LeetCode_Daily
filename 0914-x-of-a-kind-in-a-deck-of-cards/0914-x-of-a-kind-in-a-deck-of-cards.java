class Solution {
    public boolean hasGroupsSizeX(int[] deck) {
        if(deck.length==1) return false;
        HashMap<Integer,Integer> hm=new HashMap<>();

        for(int i=0;i<deck.length;i++){
            hm.put(deck[i],hm.getOrDefault(deck[i],0)+1);
        }

        
        List<Integer> ls=new ArrayList<>();
        for(int i:hm.values()){
            ls.add(i);
        }
        if(ls.size()==1) return true;
        int temp=gcd(ls.get(0),ls.get(1));
        if(temp==1) return false;
        for(int i=2;i<ls.size();i++){
            temp=gcd(temp,ls.get(i));
        }
        return temp>1;
    }
    public int gcd(int a,int b){
        while(b!=0){
            int temp=b;
            b=a%b;
            a=temp;
        }
        return a;
    }
}