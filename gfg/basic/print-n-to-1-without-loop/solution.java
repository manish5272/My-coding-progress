class Solution {
    public void printNos(int n) {
        // code here
        System.out.print(n+" ");
        if(n>1)
            printNos(n-1);
    }
}