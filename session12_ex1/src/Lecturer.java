public class Lecturer extends Staff {

    private int teachingHours;

    public Lecturer(String id, String name,
                    double baseSalary, int teachingHours) {
        super(id, name, baseSalary);
        this.teachingHours = teachingHours;
    }

    public int getTeachingHours() {
        return teachingHours;
    }

    public void setTeachingHours(int teachingHours) {
        this.teachingHours = teachingHours;
    }

    @Override
    public double calculateTotalSalary() {
        return baseSalary + teachingHours * 200000;
    }

    @Override
    public void checkPerformance() {
        if (teachingHours >= 80) {
            System.out.println("Excellent Lecturer");
        } else {
            System.out.println("Normal Lecturer");
        }
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Type: Lecturer");
        System.out.println("Teaching Hours: " + teachingHours);
        System.out.println("Total Salary: " + calculateTotalSalary());
    }
}