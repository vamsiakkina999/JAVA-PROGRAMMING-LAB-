
import java.util.Scanner;
abstract class Shape{
     Scanner sc=new Scanner(System.in);
     double s1,s2;
     double area;

     public abstract void getInput();

     public abstract void cal_Area();

     public void show_Area()
     {
        System.out.printf("Area  - %.2f\n",area);
        
     }
}
class Rectangle extends Shape{
    public void getInput()
    {
        System.out.println("Enter the sides of Rectangle");
        s1=sc.nextDouble();
        s2=sc.nextDouble();
    }
    public void cal_Area()
    {
        area=s1*s2;
    }
}
class Circle extends Shape{
    final double pi=3.142;
     public void getInput()
    {
        System.out.println("Enter the radius of Circle");
        s1=sc.nextDouble();
    }
    public void cal_Area()
    {
        area=pi*s1*s1;
    }
}
class AbstractClass
{
    public static void main(String[] args)
    {
        Shape s;
        System.out.println("Parent class reference variable holds Rectangle Instance");
        s=new Rectangle();  
        s.getInput();
        s.cal_Area();
        s.show_Area();

        System.out.println("Parent class reference variable holds Circle Instance");
        s=new Circle();
        s.getInput();
        s.cal_Area();
        s.show_Area();
    }
}