
class OddException extends Exception {

public OddException(String message) {
super(message);
}
}

class EvenOdd {

public int halfOf(int num) throws OddException {
if (num == 0 || num % 2 != 0) {
throw new OddException("OddException: The number is either odd or zero.");
}
return num / 2; 
}
}
public class Main {
public static void main(String[] args) {
EvenOdd evenOdd = new EvenOdd();
try {
int result1 = evenOdd.halfOf(10); 
System.out.println("Half of 10 is: " + result1);
} catch (OddException e) {
System.out.println(e.getMessage()); 
}

try {
int result2 = evenOdd.halfOf(7); 
System.out.println("Half of 7 is: " + result2);
} catch (OddException e) {
System.out.println(e.getMessage()); 
}

try {
int result3 = evenOdd.halfOf(0); 
System.out.println("Half of 0 is: " + result3);
} catch (OddException e) {
System.out.println(e.getMessage()); 
}
}
}