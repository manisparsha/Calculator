import java.util.*;
public class Launcher {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        String ans="";
        do { 
            
            System.out.println("Select Calculator Mode");
            System.out.println("1. Console Calculator");
            System.out.println("2. GUI Calculator");
            System.out.print("Enter choice: ");
            int choice=sc.nextInt();
            switch(choice){
                case 1->{Calc.startConsole();} 
                case 2-> {new Main(); return ;}
                default->System.out.println("Invalid Choice");
            }
            System.out.print("Do you want to continue? (y/n): ");
            ans=sc.next();
        } while (ans.equalsIgnoreCase("Y")||ans.equalsIgnoreCase("y"));
    }
}
