import java.util.Scanner;

public class StudentsDatabaseApp {
    public static void main(String[] args) {

        System.out.println("number of students to enroll");
        Scanner scanner = new Scanner(System.in);
        int numOfStudents = scanner.nextInt();
        Students[] students = new Students[numOfStudents];

        //create n number of students
        for (int i=0;i<numOfStudents;i++){
            students[i] = new Students();
            students[i].payTuitions();
        }
        //iterate through students
        for (int i=0;i<numOfStudents;i++){
            System.out.println(students[i].showInfo());
        }
    }
}
