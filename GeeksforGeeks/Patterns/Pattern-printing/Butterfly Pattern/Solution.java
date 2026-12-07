class Solution {
    public void printButterflyPattern(int n) {
        // code here
        for (int i =1; i<= 2*n-1; i++){
            int val = i<=n ?i : 2*n-i;
            if(val==n){
                for(int j =1; j<2*n; j++){
                    System.out.print("*");
                }
            }else{
                for(int j= 1; j<= val; j++){
                    System.out.print("*");
                }
                for(int j= 1; j< ((n-val)*2) ; j++){
                    System.out.print(" ");
                }
                for(int j= 1; j<=val; j++){
                    System.out.print("*");
                }
            }
            System.out.println();
        }
    }
}