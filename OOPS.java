class Pen {
   String color;
   String type;

   public void write() {
       System.out.println("Writing message");
   }

   public void printcolor() {
       // this keyword tells which object is calling the function
       System.out.println(this.color);
   }

   // Copy constructor
   Pen(Pen p) {
       this.color = p.color;
       this.type = p.type;
   }

   // Default constructor
   Pen() {
   }
}

class Student {
   String name;

   public void print() {
       System.out.println("Student: " + this.name);
   }

   // Non-parameterized constructor
   Student() {
   }

   // Parameterized constructor
   Student(String name) {
       this.name = name;
   }
}

public class OOPS {
   public static void main(String[] args) {
       Pen P1 = new Pen();
       P1.color = "Red";
       P1.type = "Gel";
       P1.write();
       P1.printcolor();

       Pen P2 = new Pen();
       P2.color = "Green";
       P2.type = "Dot";
       P2.printcolor();

       Pen P3 = new Pen(P1); // Using the copy constructor
       P3.printcolor();

       Student A1 = new Student("Payal"); // Using the parameterized constructor
       A1.print();
   }
}