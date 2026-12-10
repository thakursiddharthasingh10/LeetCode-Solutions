class Solution {
    public int fib(int n) {
        if(n<=1)
        return n;
        int last=1,start=0,curr=0;
        for(int i=2;i<=n;i++){
            curr=start+last;
            start=last;
            last=curr;
        }
        return curr;
    }
}