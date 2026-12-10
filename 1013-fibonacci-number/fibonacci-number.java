class Solution {
    public int fib(int n) {
        if(n<=1)
        return n;
        int last=1,slast=0,curr=0;
        for(int i=2;i<=n;i++){
            curr=slast+last;
            slast=last;
            last=curr;
        }
        return curr;
    }
}