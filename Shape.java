
class Circle{
    float radius;

   Circle(float r){
    radius = r;
   }

   void area(){
    System.out.println("Circle Area :"+(3.14*radius*radius));
   }

}


class Triangle{
    float base;
    float height;

   Triangle(float b,float h){
    base = b;
    height = h;
   }

   void area(){
    System.out.println("Triangle Area :"+(.5*base*height));
   }

}

class Rectangle{
    float length;
    float bredth;
    

   Rectangle(float l,float b){
    length = l;
    bredth = b;
    
   }

   void area(){
    System.out.println("Rectangle Area :"+(length*bredth));
   }

}







public class Shape{
    public static void main(String[] args){

    Circle c = new Circle(4);

    Triangle t = new Triangle(3,4);

    Rectangle r = new Rectangle(5,4);

    c.area();
    t.area();
    r.area();
    
    }
    
}