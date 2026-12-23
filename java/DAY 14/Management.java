class Employee{
    void CalculateBonus(double salary){
        System.out.println("Employee bonus");
    }
}
class Manager extends Employee{
    @Override
    void CalculateBonus(double salary){
        double bonus = salary*15/100;
        System.out.println("Salary: "+salary);
        System.out.println("Manager bonus: "+bonus);
    }
}
public class Management{
    public static void main(String[] args) {
        Manager m = new Manager();
        m.CalculateBonus(50000);
    }
    
}