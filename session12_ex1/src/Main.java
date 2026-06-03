import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StaffManagement manager = new StaffManagement();

        while (true) {

            System.out.println("\n----- STAFF MANAGEMENT-----");
            System.out.println("1. Add Staff");
            System.out.println("2. Display Staff List");
            System.out.println("3. Update Staff");
            System.out.println("4. Delete Staff");
            System.out.println("5. Exit");
            System.out.print("Choose: ");

            int choice;

            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println("Invalid input!");
                continue;
            }

            switch (choice) {

                case 1:

                    System.out.println("1. Lecturer");
                    System.out.println("2. Admin Staff");
                    System.out.print("Choose type: ");

                    int type = Integer.parseInt(sc.nextLine());

                    System.out.print("ID: ");
                    String id = sc.nextLine();

                    System.out.print("Name: ");
                    String name = sc.nextLine();

                    System.out.print("Base Salary: ");
                    double salary = Double.parseDouble(sc.nextLine());

                    if (type == 1) {

                        System.out.print("Teaching Hours: ");
                        int hours = Integer.parseInt(sc.nextLine());

                        manager.addStaff(
                                new Lecturer(id, name, salary, hours));

                    } else if (type == 2) {

                        System.out.print("Bonus: ");
                        double bonus = Double.parseDouble(sc.nextLine());

                        manager.addStaff(
                                new AdminStaff(id, name, salary, bonus));
                    }

                    System.out.println("Added successfully!");
                    break;

                case 2:

                    manager.displayAll();
                    break;

                case 3:

                    System.out.print("Enter ID to update: ");
                    String updateId = sc.nextLine();

                    Staff staff = manager.findById(updateId);

                    if (staff == null) {
                        System.out.println("Not found!");
                        break;
                    }

                    System.out.print("New Name: ");
                    staff.setName(sc.nextLine());

                    System.out.print("New Base Salary: ");
                    staff.setBaseSalary(
                            Double.parseDouble(sc.nextLine()));

                    if (staff instanceof Lecturer) {

                        Lecturer lec = (Lecturer) staff;

                        System.out.print("New Teaching Hours: ");
                        lec.setTeachingHours(
                                Integer.parseInt(sc.nextLine()));

                    } else if (staff instanceof AdminStaff) {

                        AdminStaff admin = (AdminStaff) staff;

                        System.out.print("New Bonus: ");
                        admin.setBonus(
                                Double.parseDouble(sc.nextLine()));
                    }

                    System.out.println("Updated successfully!");
                    break;

                case 4:

                    System.out.print("Enter ID to delete: ");
                    String deleteId = sc.nextLine();

                    if (manager.deleteById(deleteId)) {
                        System.out.println("Deleted successfully!");
                    } else {
                        System.out.println("Not found!");
                    }

                    break;

                case 5:

                    System.out.println("Program ended!");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}