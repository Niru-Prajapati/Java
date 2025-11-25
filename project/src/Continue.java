public class Continue {
  public static void main(String[] args) {
    System.out.println("the odd no betwwen 1 to 10 are:");
    for(int no=1;no<=10;no++){
      if(no%2==0)continue;
      System.out.println(no);
    }
  }
}
