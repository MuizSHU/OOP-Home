class A
{
    public void Hey()
    {
        System.out.println("Hello I'm Wasay.");
    }
}
class B extends A
{
    public void Hello()
    {
        System.out.println("Hello I'm Muiz.");
    }
}
public class MethodOverriding
{
    public static void main(String[] args)
    {
        B obj = new B();
        obj.Hey();
        obj.Hello();
    }
}