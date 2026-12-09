class Solution {
    static boolean isPrime(int n) {
        // code here
        boolean prime = true;
        if(n==1)
            return prime==false;
        
        for(int i=2; i*i<=n; i++){
            if(n%i == 0){
                return prime=false;
            }
        }
        return prime;
    }
}