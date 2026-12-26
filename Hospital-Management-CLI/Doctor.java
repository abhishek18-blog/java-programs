public class Doctor extends Person{
    
    String type;
    public Doctor(String Pname,String Pid,String type){
        super(Pname,Pid);
        this.type=type;
        System.out.println("Doctor available" +Pname+"of dept"+type+"ID"+getPid());

    }

    
}
