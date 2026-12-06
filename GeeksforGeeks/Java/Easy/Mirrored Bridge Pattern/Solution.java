class Solution {
    public void printMirroredBridge(int n) {
        // code here
        for (int i =1; i<=2*n; i++){
            int val =i > n ? 2 *n-i+1 : i;
            for(int j= 0; j<=n-val;j++){
                System.out.print("*");
            }
            for(int j=0; j<2*(val-1);j++){
                System.out.print(" ");
            }
            for(int j= 0; j<=n-val;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}