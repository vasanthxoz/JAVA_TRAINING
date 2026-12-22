class Employee_ {
    int Emp_id;
    String Name;
    int Salary;

    void displayDetails(){
        System.out.println(Emp_id);
        System.out.println(Name);
        System.out.println(Salary);
    }

}
class developer extends Employee_{
    developer(){

        Emp_id = 123;
        Name = "Wadhera";
        Salary = 45000;
    }
    

}

class manager extends Employee_{
    manager(){
     
        Emp_id = 987;
        Name = "Nitish";
        Salary = 75000;
    }

}
public class Employee{
    public static void main(String[] args) {
        developer d = new developer();
        manager m = new manager();
        System.out.println("Developer details:");
        d.displayDetails();
        System.out.println("Manager details:");
        m.displayDetails();
    }

}
