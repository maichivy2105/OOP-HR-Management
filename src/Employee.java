import java.util.Scanner;

public abstract class Employee implements IPaySalary {
    private int id;
    private String name;
    private double baseSalary;

//    public Employee(int id,String name, double baseSalary)
//    {
//        this.id=id;
//        this.name=name;
//        if(baseSalary > 0)
//        {
//           this.baseSalary=baseSalary;
//        }
//        else{
//            System.out.println("lương không được âm");
//        }
//    }
    public Employee(){};
    public int getId() {
        return id;
    }
    public void setId(int newId)
    {
        this.id=newId;
    }
    public String getName()
    {
        return name;
    }
    public void setName(String newName)
    {
        this.name=newName;
    }
    public double getBaseSalary()
    {
        return baseSalary;
    }
    public void setBaseSalary(double newSalary)
    {
        if(newSalary >0)
        {
            this.baseSalary=newSalary;
        }
        else {
            System.out.println("Lương không được âm");
        }
    }
    public void displayInfo()
    {
        System.out.println("Mã Id: "+id+" Tên: "+ name+" lương cơ bản: "+baseSalary);
    }
    public void addStaff(Scanner sc)
    {
        System.out.print("Nhập id: ");
        this.id = sc.nextInt();
        sc.nextLine();
        setId(id);
        System.out.print("Nhập tên: ");
        this.name = sc.nextLine();
        setName(name);
        System.out.print("Nhập lương cơ bản: ");
        this.baseSalary = sc.nextDouble();
        setBaseSalary(baseSalary);
    }
    public void updateData(Scanner sc)
    {
        System.out.println("Nhập tên mới: ");
        String newName = sc.nextLine();
        setName(newName);
        System.out.println("Nhập lương cơ bản mới: ");
        double newSal = sc.nextInt();
        sc.nextLine();
        setBaseSalary(newSal);
    }
}
