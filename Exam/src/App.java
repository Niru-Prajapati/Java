//Multi-threading means executing the multiple threads at the same time and it is efficient than multi-processing.
//Inter-thread communication in Multithreading is the mechanism by which threads in a concurrent program communicate with each other.


public class App {
    public static void main(String[] args) throws Exception {
            Customer c=new Customer();
            Thread t1=new Thread()
            {
                public void run()
                {
                    c.withdraw(20000);
                }
            };
            t1.start();
            Thread t2=new Thread()
            {
                public void run()
                {
                    c.deposit(5000);
                }
            };
            t2.start();
        }
    }
    class Customer{
        int amount=5000;
        synchronized void withdraw(int amount)
        {
            System.out.println("going to withdraw");
            if(this.amount<amount)
            {
                System.out.println("Less balance waiting for deposit");
                try{
                    wait();
                }
                catch(Exception e){}
            }
            this.amount=amount;
            System.out.println("withdraw complete");
        }
        synchronized void deposit(int amount)
        {
            System.out.println("going to deposit");
            this.amount+=amount;
            System.out.println("deposit complete");
            notify();
        }
    }
    

