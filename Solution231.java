class Solution231 {
    public boolean isPowerOfTwo(int n) {
    
    if (n<=0){
        return false;
    }

    int i=1;

    while (i<n){
        i=i*2;
    }
    return i==n;
    }
}