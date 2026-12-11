public class Employee {
    private int id;
    private String fullName;
    private String email;
    private String department;

    public Employee(int id, String fullName, String email, String department){
        this.id = id;
        this.fullName = fullName;
        this.email = email;
        this.department = department;
    }

    public int getId(){
        return this.id;
    }

    public void setId(int id){
        this.id = id;
    }

    public String getFullName(){
        return this.fullName;
    }

    public void setFullName(String fullName){
        this.fullName = fullName;
    }

    public String getEmail(){
        return this.email;
    }

    public void setEmail(String email){
        this.email = email;
    }

    public String getDepartment(){
        return this.department;
    }

    public void setDepartment(String department){
        this.department = department;
    }
}