public class ComputerSystem {
    //computer system

    public  String IPadress;
    public  String Computer;
    public int quantity;

    public ComputerSystem(String IPadress,String Computer,int quantity){
        this.IPadress=IPadress;
        this.Computer=Computer;
        this.quantity=quantity;
    }
    public void Computer(String IPadress,String Computer){
        System.out.println("The computer "+Computer+"is having IP address :"+IPadress);
    } 
    public void Computer(String Computer,int quantity){
        System.out.println("The computer "+Computer+" is managed by "+quantity+" of IP address: "+IPadress);


    }
    
}
