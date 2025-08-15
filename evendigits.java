public class evendigits {
    public static void main(String[] args) {
      int[] arr={123,234,33};  
      even(arr);

    }
    static int[] even(int[] arr){
        for(int i=0;i<arr.length;i++){
if(arr[i]%2==0){
 System.out.println("even");    
}else
System.out.println("odd");
        }
        return arr;
    }
}
