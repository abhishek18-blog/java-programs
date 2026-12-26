
import java.util.Scanner;

public class NetworkRegistrar extends Employee{
    private String IPAdress;
    private String Computer;
    public NetworkRegistrar(String Ename, String Eid, String Dept,String phno) {
        super(Ename, Eid, Dept,phno);
    }
//Getter methods
public String getIPAdress(){
    return IPAdress;
}
public String getComputer(){
    return Computer;
}

   // Setter methods to set values outside, if you want to separate setting from printing

public void setIPAdress(String IPAdress) {
    this.IPAdress = IPAdress;
}

public void setComputer(String Computer) {
    this.Computer = Computer;
}

// Method to register IP assumes IPAdress and Computer fields are already set
public void RegIP() {
    System.out.println("IP registered for " + getComputer() + " is " + getIPAdress());
}

public void RegIPWithoutComp() {
    System.out.println("IP address registered is " + getIPAdress());
}

public void work(){
        System.out.println("This managing of Network is done by "+Ename+"ID no. "+getEid()+ " (Network Registrar)");
    }

public void detailswitch(){
    Scanner scanner=new Scanner(System.in);
    int option;

    System.out.println("\n1: Register IP Address \n2: Delete IP Address \n3: Display ComputerName");
    option=scanner.nextInt();

    switch (option) {
        case 1:
            System.out.println("Registering IP 3...2...1:");
            System.out.println("Registered IP "+getIPAdress());
            break;

        case 2:
            System.out.println("Deleting IP Address 3...2...1:");
            System.out.println("IP Address "+getIPAdress()+" Deleted!!");
            break;

        case 3:
            System.out.println("The computer in use is "+getComputer() );
            break;
        default:
            System.out.println("Invalid input try another one...!");
            break;
    }
}


}
