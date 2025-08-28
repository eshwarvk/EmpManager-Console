package Controller;

import Model.EmployeeModel;
import java.util.*;
public class CreateEmp {
    public void create(Map<Integer,EmployeeModel> hm,Scanner sc){
        int id = Integer.MIN_VALUE;
        for(Map.Entry<Integer,EmployeeModel> i : hm.entrySet()){
            if(i.getValue().getId() > id)
                id = i.getValue().getId();
        }
        System.out.print("Enter Employee Id(more than)" + id + ": ");
        int i = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Employee Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Employee Age: ");
        int age = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Employee Department: ");
        String dept = sc.nextLine();
        System.out.print("Enter Employee Designation: ");
        String desi = sc.nextLine();
        System.out.print("Enter Employee Report To: ");
        String repTo = sc.nextLine();
        hm.put((id+1),new EmployeeModel(i, name,age, dept, desi, repTo));
    }
}
