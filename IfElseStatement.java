public class IfElseStatement
{
    public static void main(String[] args)
    {
        int age=18;
        if(age>18)
        {
            System.out.println("You can Vote.");
        }
        else if(age==18)
        {
            System.out.println("You can Vote in this Age.");
        }
        else
        {
            System.out.println("You cannot Vote.");
        }
    }
}