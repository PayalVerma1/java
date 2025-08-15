class Student{
    String name;
    int age;
    public void printInfo(int age){
        System.out.println(age);
    }
    public void printInfo(String name){
        System.out.println(name);
    }
}
//inheritance
class Child extends Student{
    String city;
    public void printInfo(String city) {
        System.out.println(city);
    }
}
//this is called Polymorphism where a single function used to provide differnt method either there return type is differnt or the parameter is differnt 
//this is complile time polymorphism as the error is given at the compile time 
public class OOPS2 {
    public static void main(String[] args) {
        Student S1=new Student();
        S1.name="Payal";
        S1.age=20;
        Child S2=new Child();
        S2.city="Ghaziabad";
        S1.printInfo(S1.age);
        S1.printInfo(S2.city);


    }
}
