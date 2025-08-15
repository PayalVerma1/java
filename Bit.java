public class Bit {
 public static void main(String[] args) {
    int[] arr={2,4,3,2,4,6,7};
    System.out.println(ans(arr));
 }   
 private static int ans(int[] arr){
int unique=0;
//foreach loop
for(int n:arr){
    unique^=n;
}
return unique;
 }
}
