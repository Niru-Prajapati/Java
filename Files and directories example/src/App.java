import java.io.*;
public class App {
    public static void main(String[] args) throws Exception {
        String directoryPath="E:\\JAVA";
        File directory=new File(directoryPath);
        File[] files=directory.listFiles();
        if(files !=null)
        {
            for(File file:files){
                System.out.println(file.getName());
            }
        }
    }
}
