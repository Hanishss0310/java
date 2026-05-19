import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
class GenericMapHandler {
private HashMap<String, Integer> map;
public GenericMapHandler() {
map = new HashMap<>();
}
public void addPair(String key, Integer value) {
map.put(key, value);
}
public Integer getValue(String key) {
return map.get(key);
}
public void displayAll() {
System.out.println("\nAll Key/Value Pairs in Map:");
for (Map.Entry<String, Integer> entry : map.entrySet()) {
System.out.println("Key: " + entry.getKey() + " | Value: " + entry.getValue());
}
}
}
public class GenericMapExample {
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
GenericMapHandler handler = new GenericMapHandler();
System.out.println("=== Add 5 Key/Value Pairs ===");
for (int i = 1; i <= 5; i++) {
System.out.print("Enter key " + i + ": ");
String key = sc.nextLine();
System.out.print("Enter value for " + key + ": ");
int value = sc.nextInt();
sc.nextLine(); // clear buffer
handler.addPair(key, value);
}
handler.displayAll();
System.out.print("\nEnter a key to retrieve its value: ");
String searchKey = sc.nextLine();
Integer result = handler.getValue(searchKey);
if (result != null) {
System.out.println("Value for key '" + searchKey + "' is: " + result);
} else {
System.out.println("Key '" + searchKey + "' not found in map.");
}
sc.close();
}
}