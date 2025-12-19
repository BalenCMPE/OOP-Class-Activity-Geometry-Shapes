
package geometryy;


public  class Rectangle extends shapes{
    double area;
    double perimeter;
    public double area(){
        double l=super.getx();
        double w=super.gety();
        this.area=l*w;
        return this.area;
    }
    public double getarea(){
        return area;
    }
   
    public double perimeter(){
        double l=super.getx();
        double w=super.gety();
        this.perimeter=2*(l+w);
        return this.perimeter;
    }
    public double getperimeter(){
        return perimeter;
    }
    
    void resize(){
        
    }
    @Override
    void draw(){
        int length =(int) super.getx();
        int width =(int) super.gety();
        
        for(int i=0; i<width; i++){
            for(int j=0; j<length; j++){
                if(i==0||i==width-1||j==0||j==length-1){
                    System.out.print("* ");
                }else{
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }
    
}
