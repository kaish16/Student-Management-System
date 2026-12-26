class Marks {

    String studentName = "Kaish";
    int marks = 85;

    void displayMarks() {
        System.out.println("Student: " + studentName);
        System.out.println("Marks: " + marks);

        if (marks >= 40) {
            System.out.println("Result: PASS");
        } else {
            System.out.println("Result: FAIL");
        }
    }

    public static void main(String[] args) {
        Marks m1 = new Marks();
        m1.displayMarks();
    }
}