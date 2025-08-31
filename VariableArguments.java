public class VariableArguments
{
    static int sum(int ...numbers)
    {
        int total = 0;
        for(int i=0; i<numbers.length; i++)
        {
            total+=numbers[i];
        }
        return total;
    }
    public static void main(String[] args)
    {
        System.out.println("Sum of 2 Numbers: "+ sum(5,7));
        System.out.println("Sum of 3 Numbers: "+ sum(5,7,6));
        System.out.println("Sum of 4 Numbers: "+ sum(5,7,8,9));
        System.out.println("Sum of 5 Numbers: "+ sum(5,7,1,10,13));
        System.out.println("Sum of 6 Numbers: "+ sum(5,7,14,15,67,89));
        System.out.println("Sum of 0 Numbers: "+ sum());
    }
}