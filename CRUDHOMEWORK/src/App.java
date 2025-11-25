public class App {
    public static void main(String[] args) throws Exception {
       CRUDstudent stu=new CRUDstudent();
       stu.CreateStudent(7, "ShristiShrestha", "shristi@gmail.com", "Feale");
       stu.CreateStudent(8, "RitaPrajapati", "rita@gmail.com", "Female"); 
       stu.CreateStudent(9, "rampokhrel", "ram@gmail.com", "Male"); 
       stu.CreateStudent(10, "KritiAwal", "kriti@gmail.com", "Female"); 
       stu.CreateStudent(11, "MaheshShrestha", "mahesh@gmail.com", "Male");  
       stu.FetchStudent();
    }
}
