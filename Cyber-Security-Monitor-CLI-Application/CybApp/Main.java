public class Main {

    public static void main(String[] args) {
        
    
    Employee e1=new Employee ("\nRakesh", "E123", "NormalEmployee","89613594366");
    e1.displayEinfo();
    e1.work();

    SystemAdmin s1 = new SystemAdmin("\nSuresh Oli", "A100", "AdminDept","9675165658");
    s1.work();
    
    NetworkRegistrar n1 = new NetworkRegistrar("\nBrett Lee", "N200", "NetworkDept", "9876181769");

    // Set the Computer name and IP Address
    n1.setComputer("VictorV5");
    n1.setIPAdress("192.200.400.0\n");
    n1.work();    // Call work method (overridden)


    // Register IP using the methods in NetworkRegistrar
    n1.RegIP();
    n1.RegIPWithoutComp();

    // Interactive switch-based method to demonstrate behavior
    n1.detailswitch();
    Auditor auditor1 = new Auditor("\nAlice ", " E1001", " Finance", "1234567890", "IT Systems");
    auditor1.displayEinfo();  // From Employee class
    auditor1.work();          // Overridden work method from Auditor class
    auditor1.performAudit();  // Auditor specific method
    


    ComputerSystem c1 = new ComputerSystem(" 192.123.86.42", null, 0);
   // System.out.println("<--------Method overloading------>");
    c1.Computer(" 192.202.22.10"," Dell_Celeron" );
    c1.Computer(" Acer15",3);

    Ceo c2 = new Ceo("\nAbhishek Deshmukh", "Rakesh","E-2305", "MCA", "966368414");
        c2.Employeework();
    Ceo c3 = new Ceo("\nAbhishek Deshmukh", "Suresh Oli","E-2305", "MCA", "966368414");
        c3.Systemwork();
    


}}

//1.Constructor overloading in
    //Employee class and constructor
    //SystemAdmin and constructor
    //networkRegistrar AND CONSTRUCTOR
    //Method overriding 

//2.ComputerSystem 
    //Constructor 
    //Method Overloading
