import java.util.*;
class Student {
private String name;
private int age;
private String address;
public Student(String name, int age, String address) {
this.name = name;
this.age = age;
this.address = address;
}
public String getName() { return name; }
public void setName(String name) { this.name = name; }
public int getAge() { return age; }
public void setAge(int age) { this.age = age; }
public String getAddress() { return address; }
public void setAddress(String address) { this.address = address; }
public void display() {
System.out.println("Name: " + name + ", Age: " + age + ", Address: " + address);
}
}
public class StudentDemo {
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
ArrayList<Student> students = new ArrayList<>();
System.out.println("Enter details for 10 students:");
for (int i = 1; i <= 10; i++) {
System.out.println("\nStudent " + i + ":");
System.out.print("Enter Name: ");
String name = sc.nextLine();
System.out.print("Enter Age: ");
int age = sc.nextInt();
sc.nextLine(); // Consume newline
System.out.print("Enter Address: ");
String address = sc.nextLine();
students.add(new Student(name, age, address));
}
System.out.println("\n=== Student Details (Before Reversing) ===");
for (Student s : students) {
s.display();
}
Collections.reverse(students);
System.out.println("\n=== Student Details (After Reversing) ===");
for (Student s : students) {
s.display();
}
sc.close();
}
}