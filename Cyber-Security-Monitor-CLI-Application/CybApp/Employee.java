public class Employee{
    public String Ename;
    private String Eid;
    protected String Dept;
    public String phno;


    public Employee(String Ename,String Eid,String Dept,String phno){
        this.Ename=Ename;
        this.Eid=Eid;
        this.Dept=Dept;
        this.phno=phno;

    }
    public void displayEinfo(){
        System.out.println("Employee name is "+Ename+"Eid :"+getEid()+" of the Department "+Dept+"Phone number: "+phno);
    }

    public String getEid(){
        return Eid;
    }

    public void work(){
        System.out.println("This work is done by "+Ename);
    }
}