abstract class Utilities{
  abstract void display();
}
public class abstractclass {
 public static void main(String[] args)
 {
  Utilities p=new Utilities(){
    void display()
    {
      System.out.println("Good morning");
    }
  };
  p.display();
 } 
}
