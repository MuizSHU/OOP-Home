class Employee
  {
    private int id;
    private String name;
    
    public void setId(int i)
    {
      id = i;
    }
    public void setName(String n)
    {
      name = n.toUpperCase();
    }
    
    public int getId()
    {
      return id;
    }
    public String getName()
    {
      return name;
    }
  }
public class GettersAndSetters
{
  public static void main (String[] args) 
  {
    Employee emp = new Employee();
    
    emp.setId( 12 );
    emp.setName("Syed Abdul Muiz");
    
    System.out.println("The Id is: "+emp.getId());
    System.out.println("The Name is: "+emp.getName());
    
  }
}