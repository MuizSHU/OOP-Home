public class Recursion
{
    /*static void display(int count)
    {
        if(count<10)
        {
            System.out.println("Hello Java Programming " + count);
            count++;
            display(count);
        }
    }
    public static void main(String[] args)
    {
        System.out.println("Recursion in Java.");
        display(2);
    }*/

    static int Factorial(int number)
    {
        if(number==0 || number==1)
        {
            return 1;
        }
        else
        {
            return number*Factorial(number-1);
        }
    }
    public static void main(String[] args)
    {
        System.out.println("5!= " + Factorial(5));
        System.out.println("6!= " + Factorial(6));
        System.out.println("7!= " + Factorial(7));
        System.out.println("8!= " + Factorial(8));
        System.out.println("9!= " + Factorial(9));
    }
}