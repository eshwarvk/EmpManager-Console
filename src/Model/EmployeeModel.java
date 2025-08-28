package Model;
public class EmployeeModel {
    private  int id,age;
    private String name,dept,desi,repTo;
    public EmployeeModel(int id,String name,int age,String dept,String desi,String repTo) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.dept = dept;
        this.desi = desi;
        this.repTo = repTo;        
    }
    public void setId(int id){
        this.id = id;
    }
    public void setAge(int age){
        this.age = age;
    }
    public void setName(String name){
        this.name = name;
    }
    public void setDept(String dept){
        this.dept = dept;
    }
    public void setDesi(String desi){
        this.desi = desi;
    }
    public void setRepTo(String repTo){
        this.repTo = repTo;
    }
    public int getId(){
        return id;
    }
    public int getAge(){
        return age;
    }
    public String getName(){
        return name;
    }
    public String getDept(){
        return dept;
    }
    public String getDesi(){
        return desi;
    }
    public String getRepTo(){
        return repTo;
    }
    @Override
    public String toString(){
        return String.format("ID: %d | Name: %s | Age: %d | Dept: %s | Designation: %s | Reports To: %s", 
            id,name,age,dept,desi,repTo);
    }
}