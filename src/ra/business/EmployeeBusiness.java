package ra.business;

import ra.entity.Employee;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class EmployeeBusiness {
    private static List<Employee> instance;

    public EmployeeBusiness(List<Employee> instance) {
        EmployeeBusiness.instance = instance;
    }

    public static List<Employee> getInstance() {
        instance = new ArrayList<>();
        return instance;
    }

    public void displayList(){
        System.out.println("============= Danh sách nhân viên ============");
        if (instance == null || instance.isEmpty()){
            System.out.println("Danh sách rỗng");
        }
        instance.stream().forEach(employee -> employee.displayData());
    }

    public void addEmp(){
        boolean flag = true;
        do {
            Scanner sc = new Scanner(System.in);
            System.out.println("Nhập id emp: ");
            String id = sc.nextLine();

            boolean unique = false;
            for (Employee employee : instance) {
                if (employee.getEmpId().equals(id)) {
                    System.out.println("trùng id, vui lòng nhập lại");
                    unique = true;
                    break;
                }
            }

            if (unique) continue;

            System.out.println("Nhập tên nv: ");
            String name = sc.nextLine();

            System.out.println("Nhập tuổi: ");
            int age = sc.nextInt();
            if (age < 18){
                System.out.println("phải từ 18 tuổi trở lên, nhập lại");
                continue;
            }

            System.out.println("Mức lương: ");
            double salary = sc.nextDouble();
            if (salary <= 0){
                System.out.println("mức lương phải > 0, vui lòng nhập lại");
                continue;
            }

            Employee temp = new Employee(id, name, age, salary);
            instance.add(temp);
            flag = false;
            System.out.println("Nhập thành công!");
        } while (flag);
    }

    public void updateEmp(){
//        displayList();
        if (instance == null || instance.isEmpty()){
            System.out.println("Danh sách rỗng");
            return;
        }
        System.out.println("nhập id nhân viên muốn cập nhật: ");
        Scanner sc = new Scanner(System.in);
        String idToUpdate = sc.nextLine();

        for (Employee employee : instance) {
            if (!employee.getEmpId().equals(idToUpdate)) {
                System.out.println("Id không tồn tại vui lòng nhập lại");
                return;
            }
        }

        String name;
        int age;
        double salary;
        Employee temp = new Employee();

        int index = 0;
        for (int i = 0; i < instance.size(); i++) {
            if (instance.get(i).getEmpId().equals(idToUpdate)) {
                temp = instance.get(i);
                index = i;
                break;
            }
        }

        int choice;
            System.out.println("nhập thông tin muốn cập nhật (1. tên, 2. tuổi, 3. salary, 0. thoát) ");
            Scanner sc2 = new Scanner(System.in);
            choice = sc2.nextInt();
            if (choice == 1){
                System.out.println("Nhập tên mới: ");
                name = sc.nextLine();
                temp.setEmpName(name);
            } else if(choice == 2){
                System.out.println("Nhập tuổi mới: ");
                age = sc.nextInt();
                temp.setAge(age);
            } else if (choice == 3){
                System.out.println("Nhập salary mới: ");
                salary = sc.nextDouble();
                temp.setSalary(salary);
            } else{
                System.out.println("Ko hợp lệ! thoát");
                return;
            }
        instance.set(index, temp);
    }

    void removeEmp(){

    }
    void searchByName(){
        String name;
        System.out.println("nhập tên cần tìm: ");
        Scanner sc = new Scanner(System.in);
        name = sc.nextLine();

    }
    void empSort(){

    }
    void empFilter(){

    }


}
