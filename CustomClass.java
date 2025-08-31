class Student
{
    int id;
    String name;
    int age;

    public void showDetails()
    {
        System.out.println("Id: " + id);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}
public class CustomClass
{
    public static void main(String[] args)
    {
        Student obj = new Student();
        obj.id=1;
        obj.name = "Muiz";
        obj.age=19;

        obj.showDetails();
        System.out.println("---------------");

        Student obj1 = new Student();
        obj1.id=2;
        obj1.name = "Amna";
        obj1.age=20;
        obj1.showDetails();

        System.out.println("---------------");

        Student obj2 = new Student();
        obj2.id=3;
        obj2.name = "Ayesha";
        obj2.age=21;
        obj2.showDetails();
    }
}