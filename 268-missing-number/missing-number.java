class Solution {
    public int missingNumber(int[] nums) {
    int n=nums.length;
    //Brute Force Solution
    //    for(int i=0;i<=n;i++){
    //     int flag=0;
    //     for(int j=0;j<n;j++){
    //         if(nums[j]==i){
    //             flag=1;
    //             break;
    //         }
    //     }
    //     if(flag==0)
    //     return i;
    //    } 
    //    return -1;

    //Optimal Approach
    int xor1=0,xor2=0;
    for(int i=0;i<n;i++){
    xor1=xor1^(i+1);
    xor2=xor2^nums[i];
}

   return (xor1^xor2);
    
    }
}