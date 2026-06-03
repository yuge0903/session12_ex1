import java.util.ArrayList;

public class StaffManagement {

    private ArrayList<Staff> staffList = new ArrayList<>();

    public void addStaff(Staff staff) {
        staffList.add(staff);
    }

    public void displayAll() {
        if (staffList.isEmpty()) {
            System.out.println("List is empty!");
            return;
        }

        for (Staff staff : staffList) {
            staff.displayInfo();
            staff.checkPerformance();
            System.out.println("--------------------");
        }
    }

    public Staff findById(String id) {
        for (Staff staff : staffList) {
            if (staff.getId().equalsIgnoreCase(id)) {
                return staff;
            }
        }
        return null;
    }

    public boolean deleteById(String id) {
        Staff staff = findById(id);

        if (staff != null) {
            staffList.remove(staff);
            return true;
        }

        return false;
    }

    public ArrayList<Staff> getStaffList() {
        return staffList;
    }
}