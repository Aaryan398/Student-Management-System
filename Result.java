
public class Result extends Student {

    public Result(int rollNo, String name, int marks) {
        super(rollNo, name, marks);
    }

    @Override
    public void displayDetails() {

        super.displayDetails();

        if (getMarks() >= 33) {
            System.out.println("Result: Pass");
        } else {
            System.out.println("Result: Fail");
        }

        System.out.println("-------------------");
    }
}
