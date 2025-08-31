public class Arrays
{
    public static void main(String[] args)
    {
        /*int [] age;
        age = new int[6];

        age[0] = 16;
        age[1] = 20;
        age[2] = 45;
        age[3] = 56;
        age[4] = 78;
        age[5] = 89;

        System.out.printf("The Age of First Person is %d",age[5]);

        int [] marks = {12,45,67,89,90,56,78,34,45};
        System.out.println(marks.length);

        
        for(int i=0; i<Names.length; i++)
        {
            System.out.println("The Elements are: "+Names[i]);
        }*/

        //Usng For Each Loop
        String [] Names = {"Muiz","Daniyal","Ayesha","Iman","Araf","Mohsin"};
        System.out.println("For Each Loop: ");
        for( String elements: Names)
        {
            System.out.println(elements);
        }

    }
}