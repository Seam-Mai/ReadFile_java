import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * App
 */


// public class App {
//     public static void main(String[] args) throws Exception {
//         Scanner scanner=new Scanner(System.in);
//         //Store
//         double number1;
//         double number2;
//         double result;
//         //Input

//         //Process
//         try{
//             System.out.println("Enter number: ");
//             number1=scanner.nextDouble();
//             System.out.println("Enter number: ");
//             number2=scanner.nextDouble();
//             result=number1/number2;



//             System.out.println("The result is " + result);
//         }catch(InputMismatchException e){
//             System.out.println("Error: invalid input");
//         }catch(Exception e){
//             System.out.println("Error: ");
//         }finally{
//             System.out.println("Error: ");
//         }
        
//         //Output
        
        
//     }
// }
public class App {
    private static double div(double number1, double number2) throws IllegalArgumentException{
        if(number2!=0){
            return number1/number2;
        }else{
            throw new IllegalArgumentException("Divided by zero");
        }
    }
    public static void main(String[] args) throws Exception {
        Scanner scanner=new Scanner(System.in);
        //Store
        double number1;
        double number2;
        double result;
        //Input

        //Process
        try{
            System.out.println("Enter number: ");
            number1=scanner.nextDouble();
            System.out.println("Enter number: ");
            number2=scanner.nextDouble();
            result=div(number1,number2);
            System.out.println("The result is " + result);
        }catch(InputMismatchException e){
            System.out.println("Error: invalid input");
        }catch(Exception e){
            System.out.println(e);
        }
        
        //Output
        
        
    }
}