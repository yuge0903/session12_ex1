public class AdminStaff extends Staff {

    private double bonus;

    public AdminStaff(String id, String name,
                      double baseSalary, double bonus) {
        super(id, name, baseSalary);
        this.bonus = bonus;
    }

    public double getBonus() {
        return bonus;
    }

    public void setBonus(double bonus) {
        this.bonus = bonus;
    }

    @Override
    public double calculateTotalSalary() {
        return baseSalary + bonus;
    }

    @Override
    public void checkPerformance() {
        if (bonus >= 2000000) {
            System.out.println("Excellent Admin Staff");
        } else {
            System.out.println("Normal Admin Staff");
        }
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Type: Admin Staff");
        System.out.println("Bonus: " + bonus);
        System.out.println("Total Salary: " + calculateTotalSalary());
    }
}