import java.util.Scanner;
public class Fraction {
private int numerator;
private int denominator;
public Fraction(int numerator, int denominator) {
if (denominator == 0) {
throw new ArithmeticException("Denominator cannot be zero");
}
if (denominator < 0) {
numerator = -numerator;
denominator = -denominator;
}
this.numerator = numerator;
this.denominator = denominator;
}
public Fraction add(Fraction other) {
int num = this.numerator * other.denominator + other.numerator * this.denominator;
int den = this.denominator * other.denominator;
return new Fraction(num, den);
}
public Fraction subtract(Fraction other) {
int num = this.numerator * other.denominator - other.numerator * this.denominator;
int den = this.denominator * other.denominator;
return new Fraction(num, den);
}

public Fraction multiply(Fraction other) {
int num = this.numerator * other.numerator;
int den = this.denominator * other.denominator;
return new Fraction(num, den);
}

public Fraction divide(Fraction other) {
if (other.numerator == 0) {
throw new ArithmeticException("Division by zero fraction is not allowed");
}
int num = this.numerator * other.denominator;
int den = this.denominator * other.numerator;
return new Fraction(num, den);
}
@Override
public String toString() {
if (denominator == 1)
return String.valueOf(numerator);
return numerator + "/" + denominator;
}

public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
try {
System.out.print("Enter numerator for first fraction: ");
int num1 = sc.nextInt();
System.out.print("Enter denominator for first fraction: ");
int den1 = sc.nextInt();
Fraction f1 = new Fraction(num1, den1);
System.out.print("Enter numerator for second fraction: ");
int num2 = sc.nextInt();
System.out.print("Enter denominator for second fraction: ");
int den2 = sc.nextInt();
Fraction f2 = new Fraction(num2, den2);
System.out.println("\nFirst Fraction: " + f1);
System.out.println("Second Fraction: " + f2);
System.out.print("\nChoose operation (+, -, *, /): ");
char op = sc.next().charAt(0);
Fraction result;
switch (op) {
case '+':
result = f1.add(f2);
break;
case '-':
result = f1.subtract(f2);
break;
case '*':
result = f1.multiply(f2);
break;
case '/':
result = f1.divide(f2);
break;
default:
System.out.println("Invalid operation!");
sc.close();
return;
}
System.out.println("\nResult: " + result);
} catch (ArithmeticException e) {
System.out.println("Error: " + e.getMessage());
} catch (Exception e) {
System.out.println("Invalid input! Please enter integers only.");
} finally {
sc.close();
}
}
}