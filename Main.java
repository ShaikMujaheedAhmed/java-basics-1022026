public class Main {
    public static void main(String[] args) {

        // Storing marks in array
        int[] marks = {85, 72, 90};

        // Creating Student object using constructor
        Student s1 = new Student(101, "Ahmed", marks);

        // Calling methods
        s1.calculateTotalMarks();
        s1.averagecalculation();

        String grade = s1.findGrades();
        System.out.println("Grade: " + grade);

        // Updating marks using method
        s1.storeMarks(60, 55, 70);

        System.out.println("\nAfter updating marks:");
        s1.calculateTotalMarks();
        s1.averagecalculation();
        System.out.println("Grade: " + s1.findGrades());
    }
}
