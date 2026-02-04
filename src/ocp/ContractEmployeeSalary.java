package ocp;

public class ContractEmployeeSalary implements SalaryCalculator {
    public double calculate(double baseSalary) {
        return baseSalary * 1.1;
    }
}
