// //case 1 interface and class have same methods
// interface A{
//     default void run(){
//         System.out.println("interface A");
//     }
// }

// class InterfaceCheck{
//     public void run(){
//         System.out.println("class me hai ");
//     }
// }
// public class Precedence extends InterfaceCheck implements A {
//     public static void main(String[] args) {
//         InterfaceCheck inet=new InterfaceCheck();
//         inet.run(); 
//         // output is class me hai
//         // here superclass have taken the precedence to interface means superclass method is called instead of interface default method
//     }
// }

//case 2 parent interface vs child interface
// interface A{
//     default void run(){
//         System.out.println("interface A");
//     }
// }
// interface B extends A{
//     default void run(){
//         System.out.println("interface B");
//     }
// }

// class InterfaceCheck{
//     public void run(){
//         System.out.println("class me hai ");
//     }
// }
// public class Precedence implements A {
//     public static void main(String[] args) {
//         Precedence p=new Precedence();
//         p.run(); // interface Adefault method calls
//         // output is class me hai
//         // here superclass have taken the precedence to interface means superclass method is called instead of interface default method
//     }
// }
// public class Precedence implements B {
//     public static void main(String[] args) {
//         Precedence p=new Precedence();
//         p.run(); // inetrface b class 
//         // output is class me hai
//         // here superclass have taken the precedence to interface means superclass method is called instead of interface default method
//     }
// }


//case 3 two unrelated intwrfaces
interface A{
    default void show(){
        System.out.println("interface A");
    }
}

interface B{
    default void show(){
        System.out.println("interface B");
    }
}

public class Precedence implements A,B {
    @Override
    public void show(){
        A.super.show();
        B.super.show();
        System.out.println("class me hai bhai");
    }
    public static void main(String[] args) {
        
         Precedence p=new Precedence();
        
        p.show(); // inetrface b class 
        // output is class me hai
        // here superclass have taken the precedence to interface means superclass method is called instead of interface default method
    }
}

