class A
{
    A()
    {
        System.out.println("Hello I'm Muiz");
    }
    A(int a)
    {
        System.out.println("Hello I'm Hasan "+a);
    }
}
class B extends A
{
    B()
    {
        System.out.println("Hello I'm Wasay");
    }
    B(int a, int b)
    {
        super(a);
        System.out.println("Hello I'm Fatima "+b);
    }
}
class C extends B
{
    C()
    {
        System.out.println("Hello I'm Sana");
    }
    C(int a,int b, int c)
    {
        super(a,b);
        System.out.println("Hello I'm Daniyal "+c);
    }
}
class D extends C
{
    D()
    {
        System.out.println("Hello I'm Saad");
    }
    D(int a, int b, int c, int d)
    {
        super(a,b,c);
        System.out.println("Hello I'm the Father "+d);
    }
} 
public class InheritanceConstructors
{
    public static void main(String[] args)
    {
        D obj = new D(1,2,3,4);
    }
}