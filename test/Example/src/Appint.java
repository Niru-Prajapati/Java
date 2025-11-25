public class Appint {
 
  public static void main(String[] args) throws Exception{
    D obj=new D();
     obj.display();
     obj.show();
  }
}
interface IA{
  void display();
}
interface IB{
  void show();
}
class D implements IA,IB{
  public void show(){
    System.out.println("Show method");
  }
  public void display(){
    System.out.println("Display method");
  }
}
