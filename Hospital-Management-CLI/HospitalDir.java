public class HospitalDir extends Person {
    protected String Pname;

    public HospitalDir(String Pname,String Pid){

        super(Pname, Pid);
        System.out.println("Director of this hospital"+Pname+"of id"+getPid());
    }
    void monitor(){
        System.out.println(Pname+"monitors the work of all staff including system Admin ");
    }
    
}
