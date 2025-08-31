class A
{
    float a,b,c;
    void add()
    {
        a=10;b=90;
        c=a+b;
        System.out.println("The Sum of "+a+" and "+b+" is: "+c);
    }
    void sub()
    {
        a=10;b=90;
        c=a-b;
        System.out.println("The Sub of "+a+" and "+b+" is: "+c);
    }
}
class B extends A
{
    void multi()
    {
        a=10;b=9;
        c=a*b;
        System.out.println("The Product of "+a+" and "+b+" is: "+c);
    }
    void div()
    {
        a=10;b=2;
        c=a/b;
        System.out.println("The Division of "+a+" and "+b+" is: "+c);
    }
}
class C extends B
{
    void remainder()
    {
        a=10;b=3;
        c=a%b;
        System.out.println("The Remainder of "+a+" and "+b+" is: "+c);
    }
}
public class MultiLevelInheritance
{
    public static void main(String[] args)
    {
        C obj = new C();
        obj.add();
        obj.sub();
        obj.multi();
        obj.div();
        obj.remainder();
    }
}