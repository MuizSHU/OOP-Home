class Base
{
    public int a;
    protected int b;
    int c;
    private int d;

    public void setD(int z)
    {
        d = z;
    }
    public int getD()
    {
        return d;
    }
}
class Up extends Base
{
    public int e;
}
public class SimpleInheritance
{
    public static void main(String[] args)
    {
        Up obj = new Up();
        obj.a = 10;
        obj.b = 20;
        obj.c = 30;
        //obj.d = 40; --> error
        obj.setD(40);
        System.out.println(obj.getD());
        obj.e = 50;

        System.out.println(obj.a);
        System.out.println(obj.b);
        System.out.println(obj.c);
        System.out.println(obj.e);

        int sum= obj.a + obj.b + obj.c + obj.getD() + obj.e; 

        System.out.println("The Sum of all the Numbers is: " + sum);
    }
}