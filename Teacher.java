class Teacher {

    String name = "Rahul";
    String subject = "Java";

    void display() {
        System.out.println("Teacher: " + name);
        System.out.println("Subject: " + subject);
    }

    public static void main(String[] args) {
        Teacher t1 = new Teacher();
        t1.display();
    }
}
