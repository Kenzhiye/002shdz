package ocp;

public class PermanentEmployeeSalary implements SalaryCalculator {
    public double calculate(double baseSalary) {
        return baseSalary * 1.2;
    }
}
