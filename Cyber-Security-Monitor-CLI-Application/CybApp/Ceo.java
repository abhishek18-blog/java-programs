public class Ceo extends Employee implements InnerSysAdmin, InnerEmp {
    public String CeoName;
    public Ceo(String CeoName,String Ename, String Eid, String Dept, String phno) {
        super(Ename, Eid, Dept, phno);
        this.CeoName=CeoName;
    }

    public void Employeework() {
        System.out.println("(Employee) " + Ename + " is managed by CEO Mr." + CeoName);
    }

    public void Systemwork() {
        System.out.println("(SystemAdmin) " + Ename + " is managed by CEO Mr." + CeoName);
    }
}
