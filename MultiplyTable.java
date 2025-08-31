public class MultiplyTable
{
    public static void main(String[] args)
    {
        int num=9;
        System.out.printf("Printing the Table of %d",num);
        System.out.println();
        int i;
        for( i=1; i<=10; i++)
        {
            System.out.printf("%d * %d = %d\n",num,i,num*i);
        }
    }
}