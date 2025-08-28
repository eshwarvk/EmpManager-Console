package Controller;

import Model.EmployeeModel;
import java.util.*;
public class SearchEmp {
    public void serach(Map<Integer,EmployeeModel> hm,Scanner sc){
        while(true){
            System.out.print("Enter the possible search field: (1.ID/2.Name/3.Age/4.Department/5.Designation/6.Report to/7.Exit) - ");
            int in = sc.nextInt();
            sc.nextLine();
            switch (in) {
                case 1 ->{
                    searchId(hm,sc);
                    break;
                }
                case 2 ->{
                    searchName(hm,sc);
                    break;
                }
                case 3->{
                    searchAge(hm,sc);
                    break;
                }
                case 4 -> {
                    searchDept(hm,sc);
                    break;
                }
                case 5 ->{
                    searchDesi(hm,sc);
                    break;
                }
                case 6 ->{
                    searchRepTo(hm,sc);
                    break;
                }
                case 7 ->{
                    return;
                }
            }
        }
    }   

    //id
    private void searchId(Map<Integer,EmployeeModel> hm,Scanner sc){
        while(true){
            System.out.print("Select the search category: (1.Less than/2.Greater than/3.Equal/4.Not equal/5.Exit) - ");
            int in = sc.nextInt();
            sc.nextLine();
            switch (in) {
                case 1 ->{
                    System.out.print("Enter a Number: ");
                    int num = sc.nextInt();
                    sc.nextLine();
                    for(Map.Entry<Integer,EmployeeModel> i : hm.entrySet()){
                        int id = i.getValue().getId();
                        if(num > id )
                            System.out.println(i.getValue());
                    }
                    break;
                }
                case 2 ->{
                    System.out.print("Enter a Number: ");
                    int num = sc.nextInt();
                    sc.nextLine();
                    for(Map.Entry<Integer,EmployeeModel> i : hm.entrySet()){
                        int id = i.getValue().getId();
                        if(num < id )
                            System.out.println(i.getValue());
                    }
                    break;
                }
                case 3 ->{
                    System.out.print("Enter a Number: ");
                    int num = sc.nextInt();
                    sc.nextLine();
                    for(Map.Entry<Integer,EmployeeModel> i : hm.entrySet()){
                        int id = i.getValue().getId();
                        if(num == id )
                            System.out.println(i.getValue());
                    }
                    break;
                }
                case 4 ->{
                    System.out.print("Enter a Number: ");
                    int num = sc.nextInt();
                    sc.nextLine();
                    for(Map.Entry<Integer,EmployeeModel> i : hm.entrySet()){
                        int id = i.getValue().getId();
                        if(num != id )
                            System.out.println(i.getValue());
                    }
                    break;
                }
                case 5 ->{
                    return;
                }
            }
        }
    }

    //name
    private void searchName(Map<Integer,EmployeeModel> hm,Scanner sc){
        while(true){
            System.out.print("Select the search category: (1.Equals/2.Not equals/3.Starts with/4.Ends with/5.Contains/6.Not Contains/7.Exit) - ");
            int in = sc.nextInt();
            sc.nextLine();
            switch(in){
                case 1 ->{
                    System.out.print("Enter a String: ");
                    String n = sc.nextLine();
                    for(Map.Entry<Integer,EmployeeModel> i : hm.entrySet()){
                        String name = i.getValue().getName();
                        if(name.equals(n))
                            System.out.println(i.getValue());
                    }
                    break;
                }
                case 2 ->{
                    System.out.print("Enter a String: ");
                    String n = sc.nextLine();
                    for(Map.Entry<Integer,EmployeeModel> i : hm.entrySet()){
                        String name = i.getValue().getName();
                        if(!name.equals(n))
                            System.out.println(i.getValue());
                    }
                    break;
                }
                case 3 ->{
                    System.out.print("Enter a String: ");
                    String n = sc.nextLine();
                    for(Map.Entry<Integer,EmployeeModel> i : hm.entrySet()){
                        String name = i.getValue().getName();
                        if(name.startsWith(n))
                            System.out.println(i.getValue());
                    }
                    break;
                }
                case 4 ->{
                    System.out.print("Enter a String: ");
                    String n = sc.nextLine();
                    for(Map.Entry<Integer,EmployeeModel> i : hm.entrySet()){
                        String name = i.getValue().getName();
                        if(name.endsWith(n))
                            System.out.println(i.getValue());
                    }
                    break;
                }
                case 5 ->{
                    System.out.print("Enter a String: ");
                    String n = sc.nextLine();
                    for(Map.Entry<Integer,EmployeeModel> i : hm.entrySet()){
                        String name = i.getValue().getName();
                        if(name.contains(n))
                            System.out.println(i.getValue());
                    }
                    break;
                }
                case 6 ->{
                    System.out.print("Enter a String: ");
                    String n = sc.nextLine();
                    for(Map.Entry<Integer,EmployeeModel> i : hm.entrySet()){
                        String name = i.getValue().getName();
                        if(!name.contains(n))
                            System.out.println(i.getValue());
                    }
                    break;
                }
                case 7 ->{
                    return;
                }
            }
        }
    }

    //age
    private void searchAge(Map<Integer,EmployeeModel> hm,Scanner sc){
        while(true){
            System.out.print("Select the search category: (1.Less than/2.Greater than/3.Equal/4.Not equal/5.Exit) - ");
            int in = sc.nextInt();
            sc.nextLine();
            switch (in) {
                case 1 ->{
                    System.out.print("Enter a Number: ");
                    int num = sc.nextInt();
                    sc.nextLine();
                    for(Map.Entry<Integer,EmployeeModel> i : hm.entrySet()){
                        int id = i.getValue().getAge();
                        if(num > id )
                            System.out.println(i.getValue());
                    }
                    break;
                }
                case 2 ->{
                    System.out.print("Enter a Number: ");
                    int num = sc.nextInt();
                    sc.nextLine();
                    for(Map.Entry<Integer,EmployeeModel> i : hm.entrySet()){
                        int id = i.getValue().getAge();
                        if(num < id )
                            System.out.println(i.getValue());
                    }
                    break;
                }
                case 3 ->{
                    System.out.print("Enter a Number: ");
                    int num = sc.nextInt();
                    sc.nextLine();
                    for(Map.Entry<Integer,EmployeeModel> i : hm.entrySet()){
                        int id = i.getValue().getAge();
                        if(num == id )
                            System.out.println(i.getValue());
                    }
                    break;
                }
                case 4 ->{
                    System.out.print("Enter a Number: ");
                    int num = sc.nextInt();
                    sc.nextLine();
                    for(Map.Entry<Integer,EmployeeModel> i : hm.entrySet()){
                        int id = i.getValue().getAge();
                        if(num != id )
                            System.out.println(i.getValue());
                    }
                    break;
                }
                case 5 ->{
                    return;
                }
            }
        }
    }

    //dept
    private void searchDept(Map<Integer,EmployeeModel> hm,Scanner sc){
        while(true){
            System.out.print("Select the search category: (1.Equals/2.Not equals/3.Starts with/4.Ends with/5.Contains/6.Not Contains/7.Exit) - ");
            int in = sc.nextInt();
            sc.nextLine();
            switch(in){
                case 1 ->{
                    System.out.print("Enter a String: ");
                    String n = sc.nextLine();
                    for(Map.Entry<Integer,EmployeeModel> i : hm.entrySet()){
                        String dept = i.getValue().getDept();
                        if(dept.equals(n))
                            System.out.println(i.getValue());
                    }
                    break;
                }
                case 2 ->{
                    System.out.print("Enter a String: ");
                    String n = sc.nextLine();
                    for(Map.Entry<Integer,EmployeeModel> i : hm.entrySet()){
                        String dept = i.getValue().getDept();
                        if(!dept.equals(n))
                            System.out.println(i.getValue());
                    }
                    break;
                }
                case 3 ->{
                    System.out.print("Enter a String: ");
                    String n = sc.nextLine();
                    for(Map.Entry<Integer,EmployeeModel> i : hm.entrySet()){
                        String dept = i.getValue().getDept();
                        if(dept.startsWith(n))
                            System.out.println(i.getValue());
                    }
                    break;
                }
                case 4 ->{
                    System.out.print("Enter a String: ");
                    String n = sc.nextLine();
                    for(Map.Entry<Integer,EmployeeModel> i : hm.entrySet()){
                        String dept = i.getValue().getDept();
                        if(dept.endsWith(n))
                            System.out.println(i.getValue());
                    }
                    break;
                }
                case 5 ->{
                    System.out.print("Enter a String: ");
                    String n = sc.nextLine();
                    for(Map.Entry<Integer,EmployeeModel> i : hm.entrySet()){
                        String dept = i.getValue().getDept();
                        if(dept.contains(n))
                            System.out.println(i.getValue());
                    }
                    break;
                }
                case 6 ->{
                    System.out.print("Enter a String: ");
                    String n = sc.nextLine();
                    for(Map.Entry<Integer,EmployeeModel> i : hm.entrySet()){
                        String dept = i.getValue().getDept();
                        if(!dept.contains(n))
                            System.out.println(i.getValue());
                    }
                    break;
                }
                case 7 ->{
                    return;
                }
            }
        }
    }

    //designation
    private void searchDesi(Map<Integer,EmployeeModel> hm,Scanner sc){
        while(true){
            System.out.print("Select the search category: (1.Equals/2.Not equals/3.Starts with/4.Ends with/5.Contains/6.Not Contains/7.Exit) - ");
            int in = sc.nextInt();
            sc.nextLine();
            switch(in){
                case 1 ->{
                    System.out.print("Enter a String: ");
                    String n = sc.nextLine();
                    for(Map.Entry<Integer,EmployeeModel> i : hm.entrySet()){
                        String desi = i.getValue().getDesi();
                        if(desi.equals(n))
                            System.out.println(i.getValue());
                    }
                    break;
                }
                case 2 ->{
                    System.out.print("Enter a String: ");
                    String n = sc.nextLine();
                    for(Map.Entry<Integer,EmployeeModel> i : hm.entrySet()){
                        String desi = i.getValue().getDesi();
                        if(!desi.equals(n))
                            System.out.println(i.getValue());
                    }
                    break;
                }
                case 3 ->{
                    System.out.print("Enter a String: ");
                    String n = sc.nextLine();
                    for(Map.Entry<Integer,EmployeeModel> i : hm.entrySet()){
                        String desi = i.getValue().getDesi();
                        if(desi.startsWith(n))
                            System.out.println(i.getValue());
                    }
                    break;
                }
                case 4 ->{
                    System.out.print("Enter a String: ");
                    String n = sc.nextLine();
                    for(Map.Entry<Integer,EmployeeModel> i : hm.entrySet()){
                        String desi = i.getValue().getDesi();
                        if(desi.endsWith(n))
                            System.out.println(i.getValue());
                    }
                    break;
                }
                case 5 ->{
                    System.out.print("Enter a String: ");
                    String n = sc.nextLine();
                    for(Map.Entry<Integer,EmployeeModel> i : hm.entrySet()){
                        String desi = i.getValue().getDesi();
                        if(desi.contains(n))
                            System.out.println(i.getValue());
                    }
                    break;
                }
                case 6 ->{
                    System.out.print("Enter a String: ");
                    String n = sc.nextLine();
                    for(Map.Entry<Integer,EmployeeModel> i : hm.entrySet()){
                        String desi = i.getValue().getDesi();
                        if(!desi.contains(n))
                            System.out.println(i.getValue());
                    }
                    break;
                }
                case 7 ->{
                    return;
                }
            }
        }
    }

    //report to
    private void searchRepTo(Map<Integer,EmployeeModel> hm,Scanner sc){
        while(true){
            System.out.print("Select the search category: (1.Equals/2.Not equals/3.Starts with/4.Ends with/5.Contains/6.Not Contains/7.Exit) - ");
            int in = sc.nextInt();
            sc.nextLine();
            switch(in){
                case 1 ->{
                    System.out.print("Enter a String: ");
                    String n = sc.nextLine();
                    for(Map.Entry<Integer,EmployeeModel> i : hm.entrySet()){
                        String repTo = i.getValue().getRepTo();
                        if(repTo.equals(n))
                            System.out.println(i.getValue());
                    }
                    break;
                }
                case 2 ->{
                    System.out.print("Enter a String: ");
                    String n = sc.nextLine();
                    for(Map.Entry<Integer,EmployeeModel> i : hm.entrySet()){
                        String repTo = i.getValue().getRepTo();
                        if(!repTo.equals(n))
                            System.out.println(i.getValue());
                    }
                    break;
                }
                case 3 ->{
                    System.out.print("Enter a String: ");
                    String n = sc.nextLine();
                    for(Map.Entry<Integer,EmployeeModel> i : hm.entrySet()){
                        String repTo = i.getValue().getRepTo();
                        if(repTo.startsWith(n))
                            System.out.println(i.getValue());
                    }
                    break;
                }
                case 4 ->{
                    System.out.print("Enter a String: ");
                    String n = sc.nextLine();
                    for(Map.Entry<Integer,EmployeeModel> i : hm.entrySet()){
                        String repTo = i.getValue().getRepTo();
                        if(repTo.endsWith(n))
                            System.out.println(i.getValue());
                    }
                    break;
                }
                case 5 ->{
                    System.out.print("Enter a String: ");
                    String n = sc.nextLine();
                    for(Map.Entry<Integer,EmployeeModel> i : hm.entrySet()){
                        String repTo = i.getValue().getRepTo();
                        if(repTo.contains(n))
                            System.out.println(i.getValue());
                    }
                    break;
                }
                case 6 ->{
                    System.out.print("Enter a String: ");
                    String n = sc.nextLine();
                    for(Map.Entry<Integer,EmployeeModel> i : hm.entrySet()){
                        String repTo = i.getValue().getRepTo();
                        if(!repTo.contains(n))
                            System.out.println(i.getValue());
                    }
                    break;
                }
                case 7 ->{
                    return;
                }
            }
        }
    }
}
