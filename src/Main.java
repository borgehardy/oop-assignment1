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

        System.out.println("===find by id===");
        Course found = university.findById(1);
        System.out.println(found);

        System.out.println("===Average Price===");
        System.out.println(university.averagePrice());

        System.out.println("===oop discount===");
        oop.applyDiscount(10);
        System.out.println(oop.toString());

        System.out.println("===itp is free AND close enrollment===");
        System.out.println(itp.isFree());
        itp.closeEnrollment();
        System.out.println(itp.toString());
    }

}
