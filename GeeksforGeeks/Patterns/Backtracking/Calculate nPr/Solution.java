class Solution {
    public long nPr(int n, int r) {
        // code here
        long total =1;
        for(int i =n; i>n-r;i--){
            total = total*i;
        }
        
        return total;
    }
}