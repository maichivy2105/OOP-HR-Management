import java.util.Scanner;

public class Manager extends Employee{
    private double bonus;
    public Manager(int id, String name, double baseSalary,int bonus)
    {
//        super(id,name,baseSalary);
        this.bonus=bonus;
    }
    public Manager(){};
    public double getBonus()
    {
        return bonus;
    }
    public void setBonus(double newBonus)
    {
        this.bonus=newBonus;
    }
    @Override
    public double calculateSalary()
    {
        return this.getBaseSalary() + bonus;
    }
    @Override
    public void displayInfo()
    {
        super.displayInfo();
        System.out.println("Tiền thưởng: "+bonus+" Tổng lương: "+calculateSalary());
    }
    @Override
    public void addStaff(Scanner sc)
    {
        super.addStaff(sc);
        System.out.print("Nhập tiền thưởng: ");
        this.bonus = sc.nextDouble();
    }
    @Override
    public void updateData(Scanner sc)
    {
        super.updateData(sc);
        System.out.println("Nhập bonus mới: ");
        double newB = sc.nextDouble();
        setBonus(newB);
    }
}
