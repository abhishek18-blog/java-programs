public class Nursestat extends ComputerSystem {
    String Comp;
    String Pname;
    public Nursestat(String IP,String Comp,String Pname){
        super(IP, Comp);
        this.Pname=Pname;

        System.out.println("Nurse"+Pname+" using Computer"+ Comp +" keeps the track of doses given to patients");

    }
    // void monitor(){
    //     System.out.println("Nurse"+Pname+" using Computer"+ Comp +" keeps the track of doses given to patients");
    // }
    
}
