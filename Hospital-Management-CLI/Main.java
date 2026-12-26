
import java.util.Scanner;

import javax.print.attribute.standard.MediaSize;

public class Main{

    public static void main(String[] args) {
    // Scanner sc=new Scanner(System.in);
    // System.out.println("Hospital monitoring system");
    //     System.out.println("Enter option: \n1.See registered IP \n2.Registered Computer System \n3.See doctors available");
    //    int opt =sc.nextInt();
    //    sc.nextLine();


        ComputerSystem cs=new ComputerSystem("192.654.66.6", "Acer");
        cs.regIP("DELL V15", 4);
        cs.regIP("DELL V15", "192.654.66.6");

        DocWork dw=new DocWork("Dr.Abhishek", "P-1234", "Surgeon", "LENOVO");
        dw.monitor();

        HospitalDir hd = new HospitalDir("RAJU SETH", "7865");
        hd.monitor();

        Nursestat ns=new Nursestat("182.652.67", "Mac book", "sr. Suzan");
        
        Systemadmin sm =new Systemadmin("GAURAV", "P-775");
        sm.monitor();






       

    }

    
}