    
package geometryy;
    
    
public class cube extends Rectangle{
    
    private double perimeter;
    private double area;
    private double volume;
     
    @Override
    public double area(){
        double l=super.getx();
        
        this.area=6*l*l;
        return this.area;
    }
    public double getarea(){
        return area;
    }
    @Override
     public double perimeter(){
         double l=super.getx();
         
         this.perimeter=12*l;
         return this.perimeter;
     }
     public double getperimeter(){
         return perimeter;
     }
    
     public void resize(){
         
     }
     public void display(){
         System.out.println("Area: "+getarea() +"\nParamter: "+getperimeter());
     }
     
     @Override
void draw(){
        int size = (int) super.getx();
        
        for(int i = 0; i < size; i++){
            System.out.print("  ");
        }
        for(int i = 0; i < size; i++){
            System.out.print("* ");
        }
        System.out.println();
        
        for(int i = 0; i < size-1; i++){
            for(int j = 0; j < size; j++){
                System.out.print("  ");
            }
            System.out.print("* ");
            for(int j = 0; j < size-2; j++){
                System.out.print("  ");
            }
            System.out.println("*");
        }
        
        for(int i = 0; i < size; i++){
            System.out.print("* ");
        }
        System.out.println();
    }
}
     

