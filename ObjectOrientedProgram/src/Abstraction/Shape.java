package Abstraction;

abstract class shape{
    abstract void area();
}
class circle extends shape{
    double radius = 5.8;
    void area(){
        double result =3.14 * radius * radius;
        System.out.println("Area is "+ result);
    }
}
class rectangle extends shape{
    double length = 1.6;
    double breadth = 3.4;
    void area(){
        double result = length*breadth;
        System.out.println("area is "+ result);
    }
}
class main{
    public static void main(String args[]){
        circle c = new circle();
        c.area();
        rectangle r = new rectangle();
        r.area();
    }
}