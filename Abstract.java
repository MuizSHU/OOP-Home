abstract class A
{
    abstract public void start();
}
class B extends A
{
    @Override
    public void start()
    {
        System.out.println("Number 1 Car Starts.");
    }
}
class C extends A
{
    @Override
    public void start()
    {
        System.out.println("Number 2 Bike Starts.");
    }
}
public class Abstract
{
    public static void main(String[] args)
    {
        B b1 = new B();
        b1.start();

        C c2 = new C();
        c2.start();

        System.out.println("-------------------");

        A car = new B();
        car.start();

        A bike = new C();
        bike.start();
    }
}