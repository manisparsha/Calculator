import java.util.*;
class Calc{
    static Scanner sc=new Scanner(System.in);
    public static void add(){
        System.out.println("Enter the first number:");
        int a=sc.nextInt();
        System.out.println("Enter the second number:");
        int b=sc.nextInt();
        System.out.println("The sum is:"+(a+b));
    }
    public static void sub(){
        System.out.println("Enter the first number:");
        int a=sc.nextInt();
        System.out.println("Enter the second number:");
        int b=sc.nextInt();
        System.out.println("The difference is:"+(a-b));
    }
    public static void mul(){
        System.out.println("Enter the first number:");
        int a=sc.nextInt();
        System.out.println("Enter the second number:");
        int b=sc.nextInt();
        System.out.println("The product is:"+(a*b));
    }
    public static void div(){
        System.out.println("Enter the first number:");
        int a=sc.nextInt();
        System.out.println("Enter the second number:");
        int b=sc.nextInt();
        if(b==0){
            System.out.println("Division by zero is not allowed.");
            return;
        }
        System.out.println("The quotient is:"+(a/b));
    }
    public static void mod(){
        System.out.println("Enter the first number:");
        int a=sc.nextInt();
        System.out.println("Enter the second number:");
        int b=sc.nextInt();
        if(b==0){
            System.out.println("Modulus by zero is not allowed.");
            return;
        }
        System.out.println("The remainder is:"+(a%b));
    }
    static void startConsole(){
        
        
        String ans="";
        do{
            System.out.println("Enter an operation to be performed:");
            System.out.println("1. Addition\n2. Subtraction\n3. Multiplication\n4. Division\n5. Modulus");
            int choice=sc.nextInt();
            while(choice<1||choice>5){
                System.out.println("Inavlid Choice! Please enter a valid choice:");
                choice=sc.nextInt();
            }

            switch(choice){
                case 1->add();
                case 2->sub();
                case 3->mul();
                case 4->div();
                case 5->mod();
                default->System.out.println("Invalid Choice! Try Again.");
            }
            System.out.println("Do you want to perform another operation?(y/n)");
            ans=sc.next();

        }
        while(ans.equals("y")||ans.equals("Y"));

    }
}