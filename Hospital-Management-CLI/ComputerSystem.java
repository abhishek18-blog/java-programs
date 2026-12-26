public class ComputerSystem {
    String quantity;
    private String IP;
   protected String Comp;
    public ComputerSystem(String IP,String Comp){
        this.IP=IP;
        this.Comp=Comp;

    }
    public String getIP(){
        return IP;
    }
    public void regIP(String Comp,String IP){
    
        System.out.println("Computer "+Comp+"is assigned with IP: "+getIP());

    }   
    //register ip
    public void regIP(String Comp,int quantity){
        System.out.println("Current number of Comp registered: "+quantity+"\nComputers registered are "+Comp);
        
    }

}
