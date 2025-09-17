import java.util.Scanner;

public class SalaryReadjustment {
    public static void main(String[] args) {
        Scanner objSalary = new Scanner (System.in);
        System.out.println("Insert your salary: ");
        
        Double salary = objSalary.nextDouble();
        Double newSalary = salary + (salary*0.15);
        Double INSS = newSalary*0.11;
        Double FGTS = newSalary*0.08;
        Double totalDiscount = ((newSalary*0.11)+(newSalary*0.08));
        Double finalSalary = (newSalary-((newSalary*0.11)+(newSalary*0.08)));

        System.out.printf("\nStarting salary: %.2f", salary);
        System.out.printf("\nReadjusted Salary: %.2f", newSalary);
        System.out.printf("\n11%% INSS Discount: %.2f", INSS);
        System.out.printf("\n8%% FGTS Discount: %.2f", FGTS);
        System.out.printf("\nTotal discounts INSS + FGTS: %.2f", totalDiscount);
        System.out.printf("\nFinal Salary: %.2f", finalSalary);
    }
}