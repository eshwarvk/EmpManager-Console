package View;
import Controller.CreateEmp;
import Controller.RemoveEmp;
import Controller.RepTree;
import Controller.SearchEmp;
import Controller.ShowAll;
import Model.EmployeeModel;
import java.util.*;
public class EmployeeView {
    private final Scanner sc = new Scanner(System.in);
    public Map<Integer,EmployeeModel> hm = new HashMap<>();
    public void initialize(){
        hm.put(0,new EmployeeModel(1,"Sriram",45,"Management","CEO","NULL"));
        hm.put(1,new EmployeeModel(2,"Mukund",42,"HR","HR Manager","Sriram"));
        hm.put(2,new EmployeeModel(3,"Sebastian",38,"Finance","Finance Manager","Sriram"));
        hm.put(3,new EmployeeModel(4,"Aashritha",32,"Product Manager","Dev Manager","Sriram"));
        hm.put(4,new EmployeeModel(5,"Mohammad Rafi",35,"HR","HR Lead","Mukund"));
        hm.put(5,new EmployeeModel(6,"Anjali Kumar",29,"HR","HR Associate","Mohammad Rafi"));
        hm.put(6,new EmployeeModel(7,"Joseph",40,"Finance","Finance Associate","Sebastian"));
        hm.put(7,new EmployeeModel(8,"Ramachandran",27,"Product Development","Tech Lead","Aashritha"));
        hm.put(8,new EmployeeModel(9,"Abhinaya Shankar",23,"Product Development","System Developer","Ramachandran"));
        hm.put(9,new EmployeeModel(10,"Imran Khan",28,"Product testing","QA Lead","Ramachandran"));
    }
    public void start(){
        while(true){
            System.out.println("   Welcome to Employee Management");
            System.out.println("      1.Show all record");
            System.out.println("      2.Create new Employee");
            System.out.println("      3.Search and update records");
            System.out.println("      4.Remove Employee");
            System.out.println("      5.Reporting To - Tree");
            System.out.println("      6.Exit");
            System.out.print("   Enter your choice: ");
            int in = sc.nextInt();
            sc.nextLine();
            switch(in){
                case 1 -> {
                    ShowAll obj = new ShowAll();
                    obj.display(hm);
                    break;
                }
                case 2->{
                    CreateEmp obj = new CreateEmp();
                    obj.create(hm, sc);
                    break;
                }
                case 3 ->{
                    SearchEmp obj = new SearchEmp();
                    obj.serach(hm,sc);
                    break;
                }
                case 4 ->{
                    RemoveEmp obj = new RemoveEmp();
                    obj.remove(hm, sc);
                    break;
                }
                case 5->{
                    RepTree obj = new RepTree();
                    obj.repTo(hm, sc);
                }
                case 6->{
                    return;
                }
            }
        }
    }
}
