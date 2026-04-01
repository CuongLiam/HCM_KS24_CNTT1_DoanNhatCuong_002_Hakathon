package ra.presentation;

import ra.business.EmployeeBusiness;
import ra.entity.Employee;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class EmployeeManagement {
    public static void execute(){
        List<Employee> emps = new ArrayList<>();
        EmployeeBusiness employees = new EmployeeBusiness(emps);


        Scanner sc = new Scanner(System.in);

        int choice;
        do {
            displayMenu();
            choice = Integer.parseInt(sc.nextLine());
            switch (choice){
                case 1:{
                    employees.displayList();
                    break;
                }
                case 2:{
                    employees.addEmp();
                    break;
                }
                case 3:{
                    employees.updateEmp();
                    break;
                }
                case 4:{
                    employees.removeEmp();
                    break;
                }
                case 5:{
                    employees.searchByName();

                    break;
                }
                case 6:{
                    employees.empFilter();
                    break;

                }
                case 7:{
                    employees.empSort();
                    break;

                }
                case 8:{
                    System.out.println("tạm biệt.");
                    break;
                }
                default:{
                    System.out.println("input không hợp lệ vui lòng nhập lại");
                    break;
                }
            }
        } while (choice != 8);

    }

    static void displayMenu(){
        System.out.println("""
                ======= Quản lý nhân viên ======
                1. Hiển thị danh sách nhân viên
                2. Thêm mới nhân viên
                3. Cập nật thông tin nhân viên
                4. Xoá nhân viên theo mã nhân viên
                5. tìm kiếm nhân viên theo tên
                6. Lọc danh sách nhân viên xuất sắc
                7. Sắp xếp danh sách nhân viên giảm dần theo lương
                8. thoát
                Lựa chọn của bạn: ...
                """);
    }

}
