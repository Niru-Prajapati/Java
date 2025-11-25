import java.util.*;
public class App {
    public static void main(String[] args) throws Exception {
        //Create an ArrayList of integers
        List<Integer> numbers = new ArrayList<>();
        //Adding elements to the ArrayList
        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(40);
        //Accessing elements by index
        int firstNumber = numbers.get(0);
        System.out.println("First number: " + firstNumber);
        //Iterating through the ArrayList
        System.out.println("All numbers:");
        for(int number: numbers){
            System.out.println(number);
        }
        //Checking if an element exists in the ArrayList
        boolean contains30 = numbers.contains(30);
        System.out.println("Contains 30: " + contains30);
        //Removing an element from  the ArrayList
        boolean removed20 = numbers.remove(Integer.valueOf(20)); //Removing by value
        System.out.println("Removed 20: " + removed20);
        //Clear the ArrayList
        numbers.clear();
        System.out.println("Cleared the ArrayList");
    }
}
