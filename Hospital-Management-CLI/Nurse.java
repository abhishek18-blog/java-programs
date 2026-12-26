public class Nurse extends Person{

    public Nurse(String Pname,String Pid){
        super(Pname, Pid);


    }
    void monitor(){

        System.out.println("Nurse available here monitors patients timely"+Pname+"ID: "+getPid());

    }
}