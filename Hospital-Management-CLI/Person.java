public class Person{

 protected   String Pname;
 private   String Pid;

    public Person(String Pname ,String Pid){
        this.Pname=Pname;
        this.Pid=Pid;

    }
    public String getPid(){
        return Pid;

    }
    void monitor(){
        System.out.println("The work is monitored by"+Pname);
    }

}