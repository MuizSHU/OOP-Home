class myEmployee
  {
    private int id;
    private String name;
    private int salary;

    public myEmployee(int i, String n, int s)
    {
        id = i;
        name = n;
        salary = s;
    }
    
    public void setId(int i)
    {
      id = i;
    }
    public void setName(String n)
    {
      name = n;
    }
    public void setSalary(int s)
    {
      salary = s;
    }
    
    public int getId()
    {
      return id;
    }
    public String getName()
    {
      return name;
    }
    public int getSalary()
    {
      return salary;
    }
  }
public class Constructors
{
    public static void main(String[] args)
    {
        myEmployee obj = new myEmployee(2,"ALi",40000);
        

        System.out.println(obj.getId());
        System.out.println(obj.getName());
        System.out.println(obj.getSalary());
    }
}