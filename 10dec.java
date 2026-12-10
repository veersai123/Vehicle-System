//can we craete a multiple objects from one class? yes

//constructor
-> special member of a class that is called when an object is created.
important properties

-> constructor name must be same as className
-> it has no return  type 
->it is called automatically during object creation
-> constructor can be overloaded
-> constructor can not be overridden 

//types of constructor
👉 default constructor
-> compiler provodes a default constructor only when we dont decalre any constructor

👉Zero arg constructor
class Animal{
  Animal(){}
}

👉parameterized constructor
class Animal{
  Animal(int a){}
}
👉copy constructor -> 


1? -> can constructor be private?
      yes
2? -> can constructor be static?
      No, constructor can not be static becauase they belong to obejct intialization
      ,not class itself.


3?-> what happen if we create a  👉parameterized constructor and then write new Student()?
ans : class Student {

   Student(int a){
    System.out.print("Message");
   }
}
public class Main {
    public static void main(String[] args) {
        // Creating object
        Student s1 = new Student(); ->gives error
    }
}


4? can we call one constructor from another?
class Student {
   Student(){
    System.out.println("Message1");
    this(101);
   }
   Student(int a){
    System.out.println("Message2");
   }
}

💥💥💥 4 pillars of OOPS 
-> Encapsulation -> wrapping data and methods into a sigle unit and controlling acess to data 
class Student {

    // Private data members
    private String name;
    private int age;
    // Setter methods
    public void setName(String name) {
        this.name = name;
    }
    public void setAge(int age) {
        this.age = age;
    }
    // Getter methods
    public String getName() {
        return name;
    }
    public int getAge() {
        return age;
    }
}

public class Main {
    public static void main(String[] args) {

        Student s1 = new Student();

        // Setting values using setters
        s1.setName("Deepak");
        s1.setAge(26);

        // Getting values using getters
        System.out.println(s1.getName());
        System.out.println(s1.getAge());
    }
}

class BankAccount{
    private double balance;
    public void deposite(double amt){
      if(amt>0){
        balance=balance+amt;
      }
    }
    public double getBalance(){
      return balance;
    }
}
public class Main{
  public static void main(String [] args){
    BankAccount acc=new BankAccount();
    acc.deposite(5000);
    System.out.print(acc.getBalance());
  }
}


2.inheritnace
one class acquiring properties and behaviour of another class

types of inheritnace
-> single inheritnace [one parent one child]
-> Mulitlevel [ grandParemt -parent -child]
-> Hierarchical [one parent,nultiple child]
-> multiple [multiple parent, not supported through classes in java]
->Hybrid  [Combination of inheritnace types] // diamond


3.Polymorphism
one name ,multiple form,
smae method name can ahve diffret implenataion

4.Abstraction
Hiding implenataion details and expsoing only essential functionality.


💥💥💥 important properties of priavate class

1? Can we make a top level class private ?
   No, we can can not make top level class private.

2? Can be make an inner class private?
   yes
class ATM {
    // Internal implementation
    private class PINValidator {

        boolean validate(int pin) {
            return pin == 1234;
        }
    }
    // Public method
    public void withdraw(int pin, int amount) {
        PINValidator validator = new PINValidator();
        if (validator.validate(pin)) {
            System.out.println("Withdrawal successful: " + amount);
        } else {
            System.out.println("Invalid PIN!");
        }
    }
}
public class Main {
    public static void main(String[] args) {
        ATM atm = new ATM();
        atm.withdraw(1234, 500);
        atm.withdraw(1111, 500);
    }
}









