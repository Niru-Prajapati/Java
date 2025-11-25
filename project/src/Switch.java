public class Switch {
  public static void main(String[] args){
    String browser="chrome";
    switch (browser)
    {
      case "safari":
      System.out.println("the browser is safari");
      break;
      case "edge":
      System.out.println("the browser is edge");
      break;
      case "chrome":
      System.out.println("the browser is chrome");
      break;
      default:
      System.out.println("the browser is not supported");
    }
  }
}
