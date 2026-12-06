import java.util.Scanner;
 
public class Student3 {
public static void main(String[] args) {
Scanner input = new Scanner(System.in);
 
// Requirement 1: ask for the number of sections
System.out.print("How many sections to encode? ");
int sections = input.nextInt();
 
int[][][] grades = new int[sections][2][3];
String[] subject = {"Java", "Database", "Networking"};
double average = 0, sectionTotal = 0;
 
for (int section = 0; section < grades.length; section++) {
int passed = 0; // Requirement 2.2: count of students who passed
System.out.println("\nSECTION " + (section + 1));
System.out.println("--------------------------");
for (int student = 0; student < grades[section].length; student++) {
int studentTotal = 0;
System.out.println("Student " + (student + 1) + ":");
for (int grade = 0; grade < grades[section][student].length; grade++) {
System.out.printf("%-15s:", subject[grade]);
grades[section][student][grade] = input.nextInt();
studentTotal += grades[section][student][grade];
average = studentTotal / (double) grades[section][student].length;
}
System.out.println("Average:" + average);
 
// Requirement 2.1: Passed or Failed
if (average >= 60) {
System.out.println("Remarks: Passed");
passed++;
} else {
System.out.println("Remarks: Failed");
}
}
sectionTotal += average;
double sectionAverage = sectionTotal / grades.length;
System.out.println("===============================");
System.out.printf("Section Average: %.2f%n", sectionAverage);
// Requirement 2.2: total students who passed
System.out.println("Total Students Passed: " + passed);
}
}
}