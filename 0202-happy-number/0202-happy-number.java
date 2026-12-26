class Solution {
    public int HappyHelper(int n){
        int sum=0;
        while(n>0){
            int digit=n%10;
            sum=sum+digit*digit;
            n=n/10;
        }
        return sum;
    }
    public boolean isHappy(int n) {
        //Fast Slow Pointer


        //Bruth Force
        Set<Integer> set=new HashSet<>();
        while(!set.contains(n)){
            if (n==1){
                return true;
            }
            set.add(n);
            n=HappyHelper(n);
        }
        return false;
    }
}