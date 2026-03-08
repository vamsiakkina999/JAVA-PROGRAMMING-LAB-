// Constrained code starts here
import java.util.Scanner;

class PersonDetails {
     public static void main(String[] args) {
        displayPersonalDetails();
        displayQualificationDetails();
    }
    static Scanner sc = new Scanner(System.in);
// Constrained code ends here

    static void displayPersonalDetails() {
        // complete this method
        String name=sc.nextLine();
        int age=sc.nextInt();
        sc.nextLine();
        String gender=sc.nextLine();

        System.out.println("--- Personal Details ---");
        System.out.println("Name : "+name);
        System.out.println("Age : "+age);
        System.out.println("Gender : "+gender);
        System.out.println();
    }

    static void displayQualificationDetails() {
        // complete this method
        String qualification = sc.nextLine();
        String college=sc.nextLine();
        int year=sc.nextInt();
        

        System.out.println("--- Qualification Details ---");
        System.out.println("Qualification : "+qualification);
        System.out.println("College : "+college);
        System.out.println("Year of Pass : "+year);
// Constrained code starts here
    }
}