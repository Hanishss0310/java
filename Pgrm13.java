import java.util.List;
class NumberOperations {

public <T extends Number> void calculate(List<T> numbers) {
double sum = 0;
double product = 1;
for (T num : numbers) {
sum += num.doubleValue(); 
product *= num.doubleValue();
}
System.out.println("Sum = " + sum);
System.out.println("Product = " + product);
}
}
public class GenericNumberDemo {
public static void main(String[] args) {
NumberOperations ops = new NumberOperations();
List<Integer> intList = List.of(2, 3, 4);
List<Double> doubleList = List.of(1.5, 2.5, 3.0);
System.out.println("Using Integer List:");
ops.calculate(intList);
System.out.println("\nUsing Double List:");
ops.calculate(doubleList);
}
}