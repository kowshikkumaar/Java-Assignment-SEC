import java.util.ArrayList; 
import java.util.Iterator; 
class Student<T> 
{ 
private T studentId; 
private String studentName; 
public Student(T studentId, String studentName) { 
this.studentId = studentId; 
this.studentName = studentName; 
} 
public T getStudentId() 
{ 
return studentId; 
} 
public String getStudentName() 
{ 
return studentName; 
} 
} 
public class StudentRecordManagement 
{ 
public static void main(String args[]) 
{
ArrayList<Student<Integer>> students = 
new ArrayList<Student<Integer>>(); 
students.add(new Student<Integer>(101, "Arun")); students.add(new Student<Integer>(102, "Priya")); students.add(new Student<Integer>(103, "Kavin")); 
Iterator<Student<Integer>> itr = 
students.iterator(); 
System.out.println("Student Records"); 
while(itr.hasNext()) 
{ 
Student<Integer> s = itr.next(); 
System.out.println("Student ID: " 
+ s.getStudentId()); 
System.out.println("Student Name: " 
+ s.getStudentName()); 
System.out.println(); 
} 
} 
} 
