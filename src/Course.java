public class Course {
    private static int nextId = 1;
    private String title;
    private int credits;
    private double price;
    private boolean open;
    private final int id;

    public void setCredits(int credits) {
        if (credits <= 0 || credits > 10) {
            throw new IllegalArgumentException("Credits must be between 1 and 10");
        }
        this.credits = credits;
    }

    public void setPrice(double price) {
        if (price < 0) {
            throw new IllegalArgumentException("Price must not be negative");
        }
        this.price = price;
    }

    public void setTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Title can not be empty");
        }
        this.title = title;
    }

    public Course(String title, int credits, double price) {
        this.id = nextId++;
        setTitle(title);
        setPrice(price);
        setCredits(credits);
        this.open = true;
    }

}
