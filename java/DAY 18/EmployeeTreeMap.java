
import java.util.*;

public class EmployeeTreeMap {
    public static void main(String[] args) {

        TreeMap<Integer, String> employees = new TreeMap<>();

        // Adding employee records
        employees.put(104, "David");
        employees.put(102, "Bala");
        employees.put(101, "Arun");
        employees.put(103, "Charan");

        // Display all employees
        System.out.println("All Employee Records:");
        for(Map.Entry<Integer, String> entry : employees.entrySet()) {
            System.out.println(entry.getKey() + " = " + entry.getValue());
        }

        
        System.out.println("\nEmployee ID 102: " + employees.get(102));

        
        System.out.println("Contains ID 103: " + employees.containsKey(103));

        
        System.out.println("Contains David: " + employees.containsValue("David"));

        
        employees.put(103, "Karthik");

        
        employees.putIfAbsent(105, "Ezhil");

        
        System.out.println("ID 106: " + employees.getOrDefault(106, "Not Found"));

    
        employees.replace(101, "Arun Kumar");

        
        employees.remove(104);

        
        System.out.println("Total Employees: " + employees.size());

        
        System.out.println("First Key: " + employees.firstKey());

        
        System.out.println("Last Key: " + employees.lastKey());

        
        System.out.println("Higher Key than 102: " + employees.higherKey(102));

        
        System.out.println("Lower Key than 102: " + employees.lowerKey(102));

        
        System.out.println("Ceiling Key: " + employees.ceilingKey(102));

        
        System.out.println("Floor Key: " + employees.floorKey(102));

        
        System.out.println("Employee IDs: " + employees.keySet());

        
        System.out.println("Employee Names: " + employees.values());

        
        System.out.println("\nFinal Employee Records:");
        employees.forEach((id, name) ->
            System.out.println(id + " = " + name));

        
        System.out.println("Is Empty: " + employees.isEmpty());

        // clear()
        // employees.clear();
    }
}
