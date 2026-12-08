class A{
    int x=10;
    void show(){
        System.out.println("In A");
    }
}
class B extends A{
    int x=20;
    void show(){
        System.out.println("In B");
    }
    void run(){
        System.out.println("running");
    }
}

public class OverRiding {
    public static void main(String[] args) {
        A a=new B(); // here reference is of parent and objcet is of child.
        System.out.println(a.x); // variable never override so it depends on the reference object
        a.show();
        //a.run(); gives an error as it should be present in parent class compiler checks only the refernec first in compile time 
        //we can type cast the object 
        ((B)a).run();// here we type cast into B class reference
        // no new object creared here 
    }
}