import java.util.Scanner;

public class Students {
    private String firstName;
    private String lastName;
    private int yearOfStudy;
    private int studentID ;
    private String courses;
    private int tuitionBalance = 0;
    private static int courseCost = 50000;
    private static int id = 3720;//students id starts from

    //const -prompt  name and year
    public Students(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter first name");
        this.firstName = scanner.nextLine();
        System.out.println("Enter last name");
        this.lastName = scanner.nextLine();
        System.out.println("Enter year of study :(1. Fresher (2.Second year (3.Third year (4.Final year ");
        this.yearOfStudy = scanner.nextInt();

        setStudentsID();
        enrollCourse();
    }

    //generate id unique with year of study as prefix
    private void setStudentsID(){
        id++;
        System.out.println("your student id is : ");
        this.studentID = yearOfStudy + id;
    }

    //enroll course hit q when done
    private void enrollCourse(){
        do {
            System.out.println("Enter course to enroll in (q to quit)");
            System.out.println("Available courses : ICT, CHEMISTRY, MECHANIC, BI_COM, MATHEMATICS, COMPUTER SCIENCE");
            Scanner in = new Scanner(System.in);
            String course = in.nextLine();
            if (!course.equals("q")) {
                courses = courses + " " + course+ "\n";
                tuitionBalance = tuitionBalance + courseCost;//add tuition balance to + courses selected
                System.out.println("your new course balance is :" + tuitionBalance);
            } else {
                break;
            }
        }while (1 != 0);
    }
    //view balance
    public void viewBalance(){
        System.out.println("Your balance is " + tuitionBalance);
    }

    //pay tuition
    public void payTuitions(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("make tuition payment");
        int payment = scanner.nextInt();

        tuitionBalance = tuitionBalance - payment;
        System.out.println("Thank you for your payment of ksh" + payment);
        System.out.print("new balance : ");
        viewBalance();//call view balance every time
    }
    //show status
    public String  showInfo(){
        return "name :" + firstName + " " + lastName +
                "\nYear of study " + yearOfStudy+
                "\nStudent id " + studentID +
                "\ncourses enrolled " + courses +
                "\nBalance " + tuitionBalance;

    }

}
