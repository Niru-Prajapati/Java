interface Utilities{
    public void display();
  }
  public class App {
    public static void main(String[] args)
    {
     Utilities p=new Utilities() {
      public void display()
      {
        System.out.println("Good morning");
      }
     };
     p.display();
    }
    }
  
