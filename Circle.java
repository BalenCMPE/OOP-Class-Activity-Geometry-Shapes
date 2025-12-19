
package geometryy;
import java.util.Scanner;



public class Circle extends shapes{
    
    double area;
    double perimeter;
//perimter of circle is same as it's cicumference

public double area(){
this.area =Math.PI*Math.pow(super.getradius(),2);
return this.area;
}

public double getarea(){
    return area;
}


public double perimeter(){
    this.perimeter=2 * Math.PI * super.getradius();
    return this.perimeter;
}
public double getperimeter(){
    return perimeter;
}
    @Override
    void display(){
    super.display();
    System.out.println("The Area of Cylinder: "+ getarea());
}
    
    @Override
    void input() {
        super.input();
    }
    
    void resize(){
        
    }
    @Override
    void draw(){
        int r = (int) super.getradius();
        int diameter=2*r;
        for(int i=0; i<=diameter; i++){
        for(int j=0; j<=diameter; j++){
            double circ = Math.sqrt((i-r) * (i-r) + (j-r) * (j-r));
          if(circ>r -0.5 && circ < r+0.5){
              System.out.print("* ");
        }else{
              System.out.print("  ");
          }
        }
            System.out.println();
    }
    }
    
}
