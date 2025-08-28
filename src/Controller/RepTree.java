package Controller;
import Model.EmployeeModel;
import java.util.*;
public class RepTree {
    public void repTo(Map<Integer, EmployeeModel> hm, Scanner sc) {
        System.out.print("Enter the name for report-to tree: ");
        String name = sc.nextLine();
        printTree(hm, name, 0);
    }
    private void printTree(Map<Integer, EmployeeModel> hm, String name, int level) {
        String indent = " ".repeat(level * 4);
        System.out.println(indent + name);
        for (EmployeeModel emp : hm.values()) {
            if (emp.getRepTo().equals(name)) {
                printTree(hm, emp.getName(), level + 1); 
            }
        }
    }
}
