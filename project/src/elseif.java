public class elseif {
  public static void main(String[] args) {
    String browser="chrome";
    if(browser=="safari"){
      System.out.println("the browser is safari");
    }
    else if(browser=="edge"){
      System.out.println("the browser is edge");
    }
    else if(browser=="chrome"){
      System.out.println("the browser is chrome");
    }
    else{
      System.out.println("not a supported browser");
    }
  }
}
