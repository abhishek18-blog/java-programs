
public class SystemAdmin extends Employee{
    public SystemAdmin(String Ename, String Eid, String Dept,String phno) {
        super(Ename, Eid, Dept,phno);
    }

    
    public void work(){
        System.out.println("Employees are manages by "+Ename+"(SystemAdmin)");
    } 
    
}
