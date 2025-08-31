public class Methods
{
    /*static int addNumbers(int a, int b)
    {
        int sum = a+b;
        return sum;
    }*/
     int addNumbers(int a, int b)
    {
        int sum = a+b;
        return sum;
    }
    public static void main(String[] args)
    {
        /*int num1 = 4;
        int num2 = 5;
        int result = addNumbers(num1,num2);

        System.out.println("The Sum of "+num1+" and "+num2+" is: "+result);*/

        int x=7;
        int y=10;
        int result;

        Methods obj = new Methods();
        result = obj.addNumbers(x,y);
        System.out.println("The Sum is: "+result);
    }
}