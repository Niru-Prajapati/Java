import java.util.*;
public class App {
    public static void main(String[] args) throws Exception {
        //Create a Hashmap with integer keys and String values
        Map<Integer,String> studentMap=new HashMap<>();
        //Adding key-value pairs to the map
        studentMap.put(101, "Nepal");
        studentMap.put(102, "China");
        studentMap.put(103, "India");
        studentMap.put(104, "Pakistan"); //Duplicate values are allowed
        //Display the contents of the map
        System.out.println("Map contains");
        for (Map.Entry<Integer, String> entry: studentMap.entrySet()){
            System.out.println("Key: " + entry.getKey() + ", Value:" + entry.getValue());
        }
        //Check if a key exists in the map
        boolean conatinsKey=studentMap.containsKey(102);
        System.out.println("Contains key 102:" + conatinsKey);
        //Check if a value exists in the map
        boolean containsValue = studentMap.containsValue("China");
        System.out.println("Contains value 'China':" + containsValue);
        //Get the value associated with a specific key
        String valueForKey=studentMap.get(101);
        System.out.println("Value for key 101:" + valueForKey);
        //Remove a key-value pair from the map
        String removedValue = studentMap.remove(103);
        System.out.println("Reomved value for key 103:" + removedValue);
        //Clear the map
        studentMap.clear();
        System.out.println("Cleared the map");
    }
}
