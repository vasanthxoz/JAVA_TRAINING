public class Employee_details {
    String name;
    int salary;

    void details(){
        System.out.println("Employee name: "+name);
        System.out.println("Employee salary: "+salary);
    }

    static void largest(Employee_details s1, Employee_details s2){
        
        if(s1.salary > s2.salary){
            System.out.println("Highest salary: "+s1.salary);
        }
        else{
            System.out.println("Highest salary: "+s2.salary);
        }

    }

    public static void main(String[] args) {
        Employee_details s1 = new Employee_details();
        s1.name="Vasanth";
        s1.salary=30000;
        s1.details();

        Employee_details s2 = new Employee_details();
        s2.name = "Arun";
        s2.salary=45000;
        s2.details();

        largest(s1,s2);

    }
}
