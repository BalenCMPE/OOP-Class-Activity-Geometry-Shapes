
package geometryy;

import java.util.Scanner;


public class test {
    public static void main(String[] args) {
        Scanner input1= new Scanner(System.in);
       shapes shape=null;
       int choice =0;
        while(choice !=-1){
            
        System.out.println("Choose a shape:");
            System.out.println("-1. Exit");
        System.out.println("1. Circle");
        System.out.println("2. Rectangle");
        System.out.println("3. Cube");
        System.out.print("Enter choice: ");
        
       choice = input1.nextInt();
       
       if(choice ==-1){
           System.out.println("Exiting program...");
           break;
       }
        if(choice == 1){
        shape = new Circle();
        System.out.print("Enter radius: ");
        shape.radius = input1.nextDouble();
    } else if(choice == 2){
        shape = new Rectangle();
        System.out.print("Enter length: ");
        shape.setx(input1.nextDouble());
        System.out.print("Enter width: ");
        shape.sety(input1.nextDouble());
    } else if(choice == 3){
        shape = new cube();
        System.out.print("Enter side length: ");
        shape.setx(input1.nextDouble());
    }else{
            System.out.println("Invalid, TRY A.G.A.I.N");
            continue;
    }
        shape.area();
        shape.perimeter();
        shape.display();
        System.out.println("shape drawing: ");
        shape.draw();
        }
        
    }}
    





         
         
         
         
         
     
     
     
     