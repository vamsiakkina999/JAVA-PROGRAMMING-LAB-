interface I1
{
    int x=100;
    void show();
    void message();
}
interface I2
{
    int y=200;
    void display();
    void message();
}
class Test implements I1,I2
{
    public void show()
    {
        System.out.println("This is show method");
    }
    public void display()
    {
        System.out.println("This is display method");
    }
    public void message()
    {
        System.out.println("This is message method");
    }
}
public class MultipleInheritance
{
    public static void main(String[] args)
    {
        Test i=new Test();
        i.show();
        i.display();
        i.message();
        System.out.println(I1.x);
        System.out.println(I2.y);
    }
}