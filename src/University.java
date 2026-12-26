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
    public void add(Course course) {
        if (course == null){
            throw new IllegalArgumentException("Course can not be null.");
        }
        if (courseAmount == courses.length){
            throw new IllegalStateException("List of courses is full");
        }
        courses[courseAmount] = course;
        courseAmount++;

    }
}