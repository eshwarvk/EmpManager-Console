package Controller;

import Model.EmployeeModel;
import java.util.*;
public class RemoveEmp {
    public void remove(Map<Integer,EmployeeModel> hm,Scanner sc){
        System.out.print("Enter the Employeename: ");
        String name = sc.nextLine();
        System.out.print("Enter the Employee Id: ");
        int id = sc.nextInt();
        sc.nextLine();
        for(Map.Entry<Integer,EmployeeModel> i : hm.entrySet()){
            if(i.getValue().getId()==id && i.getValue().getName().equals(name)){
                System.out.print("Enter the new Report to manager: ");
                String n = sc.nextLine();
                for(Map.Entry<Integer,EmployeeModel> j : hm.entrySet()){
                    if(j.getValue().getRepTo().equals(name))
                        j.getValue().setRepTo(n);
                }
                hm.remove(i.getKey());
                break;
            }
        }
    }
}
