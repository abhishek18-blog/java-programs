
import java.util.Scanner;

public class Main1 {
    public static void main(String[] args) {
        Animal a1=new Animal("Bird", "Black", 2,"345");
        System.out.println("This element is assigned with special ID "+a1.getAid());
        a1.setName("ALFAZ");
     //  System.out.println("Name :"+ a1.getName());
        a1.getName();
        Animal a2=new Animal("Crocodile", "Green","777");
        System.out.println("This element is assigned with special ID"+a2.getAid());
        a2.setName("CrocoNath");

        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter an option \n1.Do you want to get ID od Bird? \n2.Do you want to get ID of Corcoky? \n3.Do you want Name of Crocodile \n4.Do you want to get Name of Bird");
        int opt = scanner.nextInt();

    switch (opt) {
        case 1:
            System.out.println("ID of bird : "+a1.getAid());
            
            break;
        
        case 2:
        System.out.println("ID of croc : "+a2.getAid());
            
            break;
        
        case 3:
        System.out.println("Name of crocodile :"+a2.getName());
        break;

        case 4:
        System.out.println("Name of Bird :"+a1.getName());
        break;

        default:
            System.out.println("Invalid option");
        } 
  }
    

}