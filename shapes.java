
package geometryy;
import java.util.Scanner;

public abstract class shapes {
    private String name;
    private String color;
    public double x;
    public double y;
    public double radius;
    
    
    Scanner input= new Scanner(System.in);

    
    
    
    public void setname(String name){
        this.name=name;
        
    }
     public String getname(){
         return name;
     }
     
     
    public void setcolor(String color){
        this.color=color;
    }
     public String getcolor(){
         return color;
     }
    
     public void setradius(){
         this.radius=radius;
     }
     public double getradius(){
         return radius;
     }
     
     public void setx(double x){
         this.x=x;
     }
     public double getx(){
         return x;
     }
     public void sety(double y){
         this.y=y;
     }
     public double gety(){
         return y;
     }
     
     abstract double area();
         
     
     
    
     
     abstract double perimeter();
         
     
     
     
    
     void input(){
         System.out.println("Enter the radius: ");
         double radius=input.nextDouble();
         System.out.println("Enter the color: ");
         //input.next();
         String color=input.next();
         this.radius=radius;
         this.color=color;     
     }
     abstract void draw();
         
     
     
     void display(){
         System.out.println("The Shared Info: ");
    }
 
     abstract void resize();
         
     
     
}
