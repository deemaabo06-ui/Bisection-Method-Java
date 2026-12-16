
package BisectionMethod;

import java.util.Scanner;
public class BisectionMethod {
    
    // Function is: f(x) = x^3 + 4x^2 - 10
    public static double f(double x){
    
    return Math.pow(x, 3) + 4 * Math.pow(x, 2) - 10;
    
    }
    
   

    public static void main(String[] args) {
        
        Scanner input =new Scanner(System.in);
        
        double a,b,c,fa,fb,fc;
        double err=0.0001;
        int iteration=0;
        
        System.out.println("Enter the value of a:");
         a = input.nextDouble();
         
      System.out.println("Enter the value of b:");
         b = input.nextDouble();

         
         // for checking the interval
         
         if(f(a)*f(b)>=0){
         System.out.println("Invalid interval!");
         
         }else{
        c=(a+b)/2.0; 
        System.out.println("\nBisection Method Results");

        //repeat the untill reach the error
        
        while (Math.abs(f(c)) > err){
        fa=f(a);
        fb=f(b);
        fc=f(c);
        
       System.out.println("-------------------------");
       System.out.println("Iteration: " + iteration);
       System.out.println("a = " + a);
       System.out.println("b = " + b);
       System.out.println("c = " + c);
       System.out.println("f(a) = " + fa);
       System.out.println("f(b) = " + fb);
       System.out.println("f(c) = " + fc); 
       
       if(fa*fc<0){
       b=c;
       System.out.println("*update: b=c");
       }else{
       a=c;
       System.out.println("*update: a=c");
       
       }
       
       c=(a + b) / 2.0;
       
       iteration++; 
        
        }
        
    System.out.println("-------------------------");    
    System.out.println("Final Results:");    
    System.out.println("Approximate Root = " + c);    
    System.out.println("Number of Iterations = " + iteration);    
         
         }
        input.close();
    }
    
}
















