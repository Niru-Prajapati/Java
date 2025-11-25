public class App {
    public static void main(String[] args) throws Exception {
        Rectangle rect=new Rectangle();
        System.out.println("Value Before Changing:"+rect.a);
        rect.Display(500);
        System.out.println("Value After Changing:"+rect.a);
    }
}
class Rectangle{
    public int a=100;
    public void Display(int a)
    {
        a=a+100;
    }
}
