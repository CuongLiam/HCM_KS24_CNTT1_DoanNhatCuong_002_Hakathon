package ra.business;

import ra.entity.Employee;

import java.util.List;
import java.util.Scanner;

public class EmployeeBusiness {
    private final List<Employee> instance;
    private final Scanner scanner = new Scanner(System.in);

    public EmployeeBusiness(List<Employee> instance) {
        this.instance = instance;
    }

    public void displayList(){
        System.out.println("============= Danh sách nhân viên ============");
        if (instance == null || instance.isEmpty()){
            System.out.println("Danh sách rỗng");
            return;
        }
        instance.stream().forEach(employee -> employee.displayData());
    }

    public void addEmp(){
        boolean flag = true;
        do {
            System.out.println("Nhập id emp: ");
            String id = scanner.nextLine();

            boolean duplicated = false;
            for (Employee employee : instance) {
                if (employee.getEmpId().equals(id)) {
                    System.out.println("trùng id, vui lòng nhập lại");
                    duplicated = true;
                    break;
                }
            }

            if (duplicated) {
                continue;
            }

            System.out.println("Nhập tên nv: ");
            String name = scanner.nextLine();

            System.out.println("Nhập tuổi: ");
            int age = Integer.parseInt(scanner.nextLine());
            if (age < 18){
                System.out.println("phải từ 18 tuổi trở lên, nhập lại");
                continue;
            }

            System.out.println("Mức lương: ");
            double salary = Double.parseDouble(scanner.nextLine());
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
        String idToUpdate = scanner.nextLine();

        Employee temp = null;
        for (int i = 0; i < instance.size(); i++) {
            if (instance.get(i).getEmpId().equals(idToUpdate)) {
                temp = instance.get(i);
                break;
            }
        }

        if (temp == null) {
            System.out.println("Id không tồn tại vui lòng nhập lại");
            return;
        }

        int choice;
        System.out.println("nhập thông tin muốn cập nhật (1. tên, 2. tuổi, 3. salary, 0. thoát) ");
        choice = Integer.parseInt(scanner.nextLine());
        if (choice == 1){
            System.out.println("Nhập tên mới: ");
            String name = scanner.nextLine();
            temp.setEmpName(name);
        } else if(choice == 2){
            System.out.println("Nhập tuổi mới: ");
            int age = Integer.parseInt(scanner.nextLine());
            if (age < 18) {
                System.out.println("phải từ 18 tuổi trở lên, nhập lại");
                return;
            }
            temp.setAge(age);
        } else if (choice == 3){
            System.out.println("Nhập salary mới: ");
            double salary = Double.parseDouble(scanner.nextLine());
            if (salary <= 0) {
                System.out.println("mức lương phải > 0, vui lòng nhập lại");
                return;
            }
            temp.setSalary(salary);
        } else{
            System.out.println("Ko hợp lệ! thoát");
            return;
        }
        System.out.println("Cập nhật thành công!");
    }

    public void removeEmp(){
        if (instance == null || instance.isEmpty()){
            System.out.println("Danh sách rỗng");
            return;
        }
        System.out.println("Nhập id nhân viên muốn xóa: ");
        String idToDelete = scanner.nextLine();

        boolean removed = instance.removeIf(employee -> employee.getEmpId().equals(idToDelete));
        if (removed) {
            System.out.println("Xóa thành công!");
        } else {
            System.out.println("Id không tồn tại");
        }

    }
    public void searchByName(){
        String name;
        System.out.println("nhập tên cần tìm: ");
        name = scanner.nextLine();

        List<Employee> matched = instance.stream()
                .filter(employee -> employee.getEmpName().toLowerCase().contains(name.toLowerCase()))
                .toList();

        if (matched.isEmpty()) {
            System.out.println("Không tìm thấy nhân viên phù hợp");
            return;
        }

        System.out.println("Kết quả tìm kiếm:");
        matched.forEach(Employee::displayData);

    }
    public void empSort(){
        if (instance == null || instance.isEmpty()){
            System.out.println("Danh sách rỗng");
            return;
        }
        instance.sort((employee1, employee2) -> Double.compare(employee2.getSalary(), employee1.getSalary()));
        System.out.println("Đã sắp xếp giảm dần theo lương");

    }
    public void empFilter(){
        if (instance == null || instance.isEmpty()){
            System.out.println("Danh sách rỗng");
            return;
        }

        List<Employee> excellent = instance.stream()
                .filter(employee -> employee.getSalary() >= 2000)
                .toList();

        if (excellent.isEmpty()) {
            System.out.println("Không có nhân viên xuất sắc");
            return;
        }

        System.out.println("Danh sách nhân viên xuất sắc:");
        excellent.forEach(Employee::displayData);

    }


}
