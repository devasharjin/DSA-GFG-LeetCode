class Solution {
    public void printHollowRect(int n, int m) {
        // code here
        for(int i = 1; i<=n;i++){
            for(int j=1;j<=m;j++){
                if(i==1 || j==m || j==1 || i==n ){
                    System.out.print("*");
                }
                else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}