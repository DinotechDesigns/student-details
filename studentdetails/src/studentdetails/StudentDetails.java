package studentdetails;
import java.util.Scanner;

public class StudentDetails {
	
	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);
	        int[] marks = new int[5];
	        int total = 0;

	        // Step 1: Read marks for 5 subjects
	        System.out.println("Enter marks for 5 subjects (out of 100):");
	        for (int i = 0; i < 5; i++) {
	            System.out.print("Subject " + (i + 1) + ": ");
	            marks[i] = sc.nextInt();
	            total += marks[i];
	        }

	        // Step 2: Calculate average
	        double average = total / 5.0;

	        // Step 3: Determine grade
	        System.out.println("\n--- Result ---");
	        System.out.println("Total Marks: " + total);
	        System.out.println("Average: " + average);

	        // Step 4: Grade logic
	        if (average < 35) {
	            System.out.println("Result: Fail");
	        } else if (average >= 35 && average < 45) {
	            System.out.println("Grade: D");
	        } else if (average >= 45 && average < 60) {
	            System.out.println("Grade: C");
	        } else if (average >= 60 && average < 80) {
	            System.out.println("Grade: B");
	        } else if (average >= 80 && average <= 100) {
	            System.out.println("Grade: A");
	        } else {
	            System.out.println("Invalid marks entered!");
	        }

	        sc.close();
	    }
	
	/*
	 * private String name; private int age; private String address;
	 * 
	 * 
	 * public StudentDetails(String name, int age, String address) { this.name =
	 * name; this.age = age; this.address = address; //parameterized constructor }
	 * 
	 * public String getName() { return name; }
	 * 
	 * public void setName(String name) { this.name = name; }
	 * 
	 * public int getAge() { return age; }
	 * 
	 * public void setAge(int age) { this.age = age; }
	 * 
	 * public String getAddress() { return address; }
	 * 
	 * public void setAddress(String address) { this.address = address; }
	 * 
	 * public void displayDetails(){ //System.out.println("Name:" +name, "Age:"
	 * +age, "Address:" +address); System.out.println("Name: " + name + ", Age: " +
	 * age + ", Address: " + address);
	 * 
	 * 
	 * }
	 * 
	 * public static void main(String []args) {
	 * 
	 * StudentDetails StudentOne = new StudentDetails ("Dino", 20, "Kanyakumari");
	 * StudentDetails StudentTwo = new StudentDetails ("Ajay", 20, "Chennai");
	 * 
	 * 
	 * StudentOne.displayDetails(); StudentTwo.displayDetails();
	 * 
	 * 
	 * }
	 */

}
