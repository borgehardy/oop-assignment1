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

    public Course(String title) {
        this(title, 3, 0);

    }

    public String getTitle() {
        return title;
    }

    public int getCredits() {
        return credits;
    }

    public double getPrice() {
        return price;
    }

    public int getId() {
        return id;
    }

    public boolean isOpen() {
        return open;
    }

    public void applyDiscount(double percent) {
        if (percent < 0 || percent > 100) {
            throw new IllegalArgumentException("Discount percent must be between 0 and 100!");
        }
        double newPrice = price - price * percent / 100;
        setPrice(newPrice);
    }

    @Override
    public String toString() {
        return "Course{id=" + id + ", title=" + title + ", credits=" + credits + ", price=" + price + ", open=" + open + "}";
    }

    public boolean isFree() {
        return price == 0;
    }

    public void openEnrollment() {
        open = true;

    }

    public void closeEnrollment() {
        open = false;
    }

}






