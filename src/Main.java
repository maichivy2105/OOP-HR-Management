//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    ArrayList<Employee> hrList=new ArrayList<>();
    Scanner sc= new Scanner(System.in);
    int choice;
    do{
        System.out.println("---Hệ thống quản lý nhân sự IT---");
        System.out.println("1. Thêm nhân viên mới");
        System.out.println("2. Hiển thị toàn bộ nhân viên");
        System.out.println("3. Tìm kiếm nhân viên theo ID");
        System.out.println("4. Xóa nhân viên theo ID");
        System.out.println("5. Lọc danh sách chỉ xem Manager hoặc Developer");
        System.out.println("6. Sắp xếp nhân viên theo tổng lương giảm dần");
        System.out.println("7. Sửa dữ liệu nhân viên");
        System.out.println("8. Thoát chương trình");
        System.out.println("Mời bạn chọn chức năng");
        choice = sc.nextInt();
        sc.nextLine();

        switch (choice){
            case 1:
                int type;
                do {
                    System.out.println("Chọn loại NV: 1. Developer | 2. Manager");
                    type = sc.nextInt();
                    sc.nextLine();
                    if (type == 1) {
                        Developer dv = new Developer();
                        dv.addStaff(sc);
                        hrList.add(dv);
                    } else if (type == 2) {
                        Manager mn = new Manager();
                        mn.addStaff(sc);
                        hrList.add(mn);
                    } else {
                        System.out.println("Chỉ được chọn 1 hoặc 2");
                    }
                }while (type != 1 && type != 2);
                break;
            case 2:
                for(int i =0; i< hrList.size();i++)
                {
                    hrList.get(i).displayInfo();
                }
                break;
            case 3:
                System.out.println("Nhập Id cần tìm: ");
                int findId = sc.nextInt();
                sc.nextLine();
                boolean found3 = false;
                for(int i=0;i<hrList.size();i++)
                {
                    if(hrList.get(i).getId()==findId)
                    {
                        hrList.get(i).displayInfo();
                        found3= true;
                        break;
                    }
                }
                if(!found3)
                {
                    System.out.println("Không tìm thấy");
                }
                break;
            case 4:
                System.out.println("Nhập mã ID cần xóa: ");
                int delId= sc.nextInt();
                sc.nextLine();
                boolean found4 = false;
                for(int i=0;i<hrList.size();i++)
                {
                    if(hrList.get(i).getId()==delId)
                    {
                        hrList.remove(i);
                        System.out.println("Đã xóa nhân viên thành công");
                        found4 = true;
                        break;
                    }
                }
                if(!found4)
                {
                    System.out.println("Không tìm thấy");
                }
                break;
            case 5:
                int filter;
                do {
                    System.out.println("Chọn loại NV: 1. Manager | 2. Developer");
                    filter = sc.nextInt();
                    sc.nextLine();
                    if (filter == 1) {
                        for (int i = 0; i < hrList.size(); i++) {
                            if (hrList.get(i) instanceof Manager) {
                                hrList.get(i).displayInfo();
                            }
                        }
                    } else if (filter ==2) {
                        for (int i = 0; i < hrList.size(); i++) {
                            if (hrList.get(i) instanceof Developer) {
                                hrList.get(i).displayInfo();
                            }
                        }
                    }
                    else{
                        System.out.println("Không có nhân viên nào");
                    }
                }while(filter !=1&&filter!=2);
                break;
            case 6:
                for(int i = 0; i<hrList.size();i++)
                {
                    for(int j =i+1;j<hrList.size();j++)
                    {
                        if(hrList.get(i).calculateSalary()<hrList.get(j).calculateSalary())
                        {
                            Employee temp = hrList.get(i);
                            hrList.set(i,hrList.get(j));
                            hrList.set(j,temp);
                        }
                    }
                }
                for(int z = 0; z<hrList.size();z++)
                {
                    hrList.get(z).displayInfo();
                }
                System.out.println("Đã sắp xếp lương theo thứ tự giảm dần");
                break;
            case 7:
                System.out.println("Nhập ID bạn muốn sửa: ");
                int upId = sc.nextInt();
                sc.nextLine();
                boolean checked = false;
               for(int i=0;i<hrList.size();i++)
               {
                   if(hrList.get(i).getId()==upId && hrList.get(i) instanceof Developer)
                   {
                       checked = true;
                       Employee el =  hrList.get(i);
                       el.updateData(sc);
                       System.out.println("Sửa thành công");
                       break;
                   } else if (hrList.get(i).getId()==upId && hrList.get(i) instanceof Manager) {
                       checked =true;
                       Employee el =  hrList.get(i);
                       el.updateData(sc);
                       System.out.println("Sửa thành công");
                       break;
                   }
               }
               if(!checked)
               {
                   System.out.println("Không tìm thấy");
               }
               break;
        }
    }while (choice !=8);
}
