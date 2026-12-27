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
        if (course == null) {
            throw new IllegalArgumentException("Course can not be null.");
        }
        if (courseAmount == courses.length) {
            throw new IllegalStateException("List of courses is full");
        }
        courses[courseAmount] = course;
        courseAmount++;

    }

    public Course findById(int id) {
        for (int i = 0; i < courseAmount; i++) {
            if (courses[i].getId() == id) {
                return courses[i];
            }
        }
        return null;
    }

    public boolean removeById(int id) {
        for (int i = 0; i < courseAmount; i++) {
            if (courses[i].getId() == id) {
                courses[i] = courses[courseAmount - 1];
                courses[courseAmount - 1] = null;
                courseAmount--;
                return true;
            }
        }
        return false;
    }

    public double averagePrice() {
        if (courseAmount == 0) {
            throw new IllegalStateException("There are no courses");
        }
        double sum = 0d;
        for (int i = 0; i < courseAmount; i++) {
            sum += courses[i].getPrice();
        }
        return sum / courseAmount;
    }

    public Course[] getOpenCourses() {
        int openCount = 0;
        for (int i = 0; i < courseAmount; i++) {
            if (courses[i].isOpen()) {
                openCount++;
            }
        }
        Course[] result = new Course[openCount];
        int index = 0;
        for (int i = 0; i < courseAmount; i++) {
            if (courses[i].isOpen()) {
                result[index] = courses[i];
                index++;
            }
        }
        return result;
    }

    public void printAll() {
        if (courseAmount == 0){
            throw new IllegalStateException("There are no courses");
        }
        for (int i = 0; i < courseAmount; i++) {
            System.out.println(courses[i]);
        }
    }
}