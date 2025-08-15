package Search_Sort;
public class D2 {
    public static boolean matrixsearch(int [][] matrix,int target){
        int rows=matrix.length;
        int cols=matrix[0].length;
        int row=0;
        int col=cols-1;
        while(row<rows && col>=0){
            if(matrix[row][col]==target){
                return true;
            
            }
            else if(matrix[row][col]<target){
                row++;
            }
            else{
                col--;
            }
            
        } 
        return false; // Target not found
    }
public static void main(String[] args){
    int[][] matrix={
        {10,20,30,40},
        {14,23,34,50},
        {28,29,37,90},
        {40,44,56,70},
    };
    int target=44;
    boolean ans=matrixsearch(matrix,target);
    System.out.println(ans);
}
};