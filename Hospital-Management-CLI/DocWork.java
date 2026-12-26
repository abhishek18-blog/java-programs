public class DocWork extends Doctor{
   public  String comp;
    public DocWork(String Pname,String Pid,String type,String comp){
        super(Pname,Pid,type);


        this.comp=comp;
    
        System.out.println("Dr. "+Pname+" is using "+ " Computer"+comp);

    }
   
    
}
