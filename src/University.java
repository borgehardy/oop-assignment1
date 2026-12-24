public class University {
    private Course[] courses;
    private int courseAmount;

    public University(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be more than zero");
        }
        courses = new Course[capacity];
        courseAmount = 0;
    }
}