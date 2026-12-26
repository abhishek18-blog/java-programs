public class Systemadmin extends Person{

    public Systemadmin(String Pname,String Pid){
        super(Pname, Pid);

    }
    void monitor(){
        System.out.println(Pname+"monitors Doctor Work station and nurse Work station ");
    }
    
}
