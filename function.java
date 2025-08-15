// import java.util.Arrays;
// public class function {
//  public static void main(String[] args) {
//   fun(23);
// fun("payal");
//  }  
//  static void fun(int a){
//    System.out.println(a);
// }

// static void fun(String a){
//    System.out.println(a);
// }
// }

public class function{
    public static void main(String[] args) {
        int[][] a={
            {1,2,3},
            {2,3},
            {3,4,5}

        };
        for(int row=0;row <a.length;row++){
            for(int col=0; col<a[row].length;col++){
                System.out.println(a[row][col]+"");
            }
            System.out.println();
        }
    }
}