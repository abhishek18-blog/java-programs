public class Auditor extends Employee {
    private String auditArea;

    public Auditor(String Ename, String Eid, String Dept, String phno, String auditArea) {
        super(Ename, Eid, Dept, phno);
        this.auditArea = auditArea;
    }

    public String getAuditArea() {
        return auditArea;
    }

    public void setAuditArea(String auditArea) {
        this.auditArea = auditArea;
    }

    @Override
    public void work() {
        System.out.println("\n"+Ename + " is auditing the area: " + auditArea);
    }

    public void performAudit() {
        System.out.println("\n"+Ename + " is performing an audit in " + auditArea);
    }
}
