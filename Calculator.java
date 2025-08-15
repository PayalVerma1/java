import java.util.Scanner;
public class Calculator {
      public static void main(String[] args) {
        int ans=sum();
        int ans2=sum3(2,3);
        System.out.println(ans2);
        System.out.println(ans);
    }
    static int sum3(int a,int b){
       int sum3=a+b;
       return sum3;
    }
  static int sum(){
 Scanner in =new Scanner(System.in);
 int a=in.nextInt();
 int b=in.nextInt();
int c=a+b;
return c;
  }
}