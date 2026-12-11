
public class Main {

    public static void main(String[] args) {

        Result[] students = new Result[5];

        students[0] = new Result(1, "Rahul", 85);
        students[1] = new Result(2, "Aman", 75);
        students[2] = new Result(3, "Rohit", 65);
        students[3] = new Result(4, "Vikas", 90);
        students[4] = new Result(5, "Karan", 25);

        System.out.println("STUDENT MANAGEMENT SYSTEM");
        System.out.println("=========================");

        for (Result s : students) {
            s.displayDetails();
        }
    }
}
