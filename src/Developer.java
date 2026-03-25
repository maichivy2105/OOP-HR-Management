import java.sql.SQLOutput;
import java.util.Scanner;

public class Developer extends Employee{
    private int overtimeHour;
    public Developer(int id, String name, double baseSalary,int overtimeHour)
    {
//        super(id,name,baseSalary);
        if(overtimeHour > 0)
        {
            this.overtimeHour=overtimeHour;
        }
        else{
            System.out.println("Số giờ không được âm");
        }
    }
    public Developer(){};
    public int getOvertimeHour()
    {
        return overtimeHour;
    }
    public void setOvertimeHour(int newOT)
    {
        this.overtimeHour=newOT;
    }
    @Override
    public double calculateSalary()
    {
        return this.getBaseSalary()+(overtimeHour * 20000);
    }
    @Override
    public void displayInfo()
    {
        super.displayInfo();
        System.out.println("Giờ OT: "+ overtimeHour+" Tổng lương: "+calculateSalary());
    }
    @Override
    public void addStaff(Scanner sc)
    {
        super.addStaff(sc);
        System.out.print("Nhập số giờ OT: ");
        this.overtimeHour = sc.nextInt();
    }
    @Override
    public void updateData(Scanner sc)
    {
        super.updateData(sc);
        System.out.println("Nhập số giờ OT mới");
        int newOT= sc.nextInt();
        setOvertimeHour(newOT);
    }

}
