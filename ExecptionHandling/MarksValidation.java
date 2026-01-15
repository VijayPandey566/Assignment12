package ExecptionHandling;

public class MarksValidation {

    static void validate(int marks)
            throws InvalidMarksException {

        if (marks < 0 || marks > 100) {
            throw new InvalidMarksException(
                "Marks must be between 0 and 100."
            );
        }
        System.out.println("Marks saved successfully!");
    }

    public static void main(String[] args) {
        try {
            validate(120);
        } catch (InvalidMarksException e) {
            System.out.println(e.getMessage());
        }
    }
}
