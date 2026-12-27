public class CourseTest {
    private static void check(String name, boolean ok) {
        System.out.println((ok ? "PASS" : "FAIL") + " - " + name);
    }
    public static void main(String[] args) {

        //norm
        Course c = new Course("Calculus", 5, 20000);
        check("title is saved", c.getTitle().equals("Calculus"));
        check("credits are saved", c.getCredits() == 5);
        check("price is saved", c.getPrice() == 20000);
        //boundary
        check("Calculus is the smallest valid credits", new Course("Tiny", 1, 20000).getCredits() == 1);
        check("price 0 is accepted", new Course("Free", 3, 0).getPrice() == 0);

        check("Big is the biggest valid credits", new Course("Big", 10, 30000).getCredits() == 10);

        boolean rejected = false;
        try {
            new Course("Bad", 0, 20000);
        } catch (IllegalArgumentException e) {
            rejected = true;
        }
        check("credits 0 are rejected", rejected);

        boolean rejectedPrice = false;
        try {
            new Course("rPrice", 5, -1);
        } catch (IllegalArgumentException e) {
            rejectedPrice = true;
        }
        check("negative price is rejected", rejectedPrice);

        boolean rejectedTitle = false;
        try {
            new Course("", 2, 20000);
        } catch (IllegalArgumentException e) {
            rejectedTitle = true;
        }
        check("Empty title is rejected", rejectedTitle);
    }
}
