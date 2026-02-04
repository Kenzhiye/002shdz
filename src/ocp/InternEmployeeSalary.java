package ocp;

public class InternEmployeeSalary implements SalaryCalculator {
    public double calculate(double baseSalary) {
        return baseSalary * 0.8;
    }
}
