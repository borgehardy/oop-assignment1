public class Main{
    public static void main(String[] args) {
        University university = new University(5);
        Course oop = new Course("Object Oriented Programming", 5, 20000.0);
        Course itp = new Course("Introduction to Programming");
        university.add(oop);
        university.printAll();
        System.out.println("=======");
        university.add(itp);
        university.printAll();
    }

}
