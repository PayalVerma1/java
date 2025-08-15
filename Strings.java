import java.util.*;
public class Strings{
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        //If you want to take more than one word then use nextLine() otherwise use next()
        String name= sc.nextLine();
        System.out.println("Hello "+name);
        for(int i=0;i<name.length();i++){
            System.out.println(name.charAt(i));
        };
        //name1.compareTo(name2) compares the string name1 to name2  let name1=hello and name2=wello then name 1>name2 use this method instead of name1==name2
        String name3=name.substring(2,4);
        System.out.println(name3);
}
}