class One
{
    int m;
    public void setA(int m)
    {
        this.m = m;
    }
    public int getA()
    {
        return m;
    }
}
public class Keywords
{
    public static void main(String[] args)
    {
        One obj = new One();

        obj.setA(10);
        System.out.println("The Value is: " + obj.getA());
    }
}