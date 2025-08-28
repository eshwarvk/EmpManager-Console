package Controller;
import Model.EmployeeModel;
import java.util.*;

public class ShowAll{
    public void display(Map<Integer,EmployeeModel> hm){
        for(Map.Entry<Integer,EmployeeModel> i : hm.entrySet()){
            System.out.println(i.getValue());
        }
    }
}