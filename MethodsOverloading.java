public class MethodsOverloading
{
    static void changeArrayElement(int [] arr)
    {
        arr[0] = 60;
    }
    public static void main(String[] args)
    {
        int [] age = {10,25,50,68,75};
        System.out.println("The Array Element is: " + age[0]);
        changeArrayElement(age);
        System.out.println("The Array Element After Changing is: " + age[0]);
    }
}