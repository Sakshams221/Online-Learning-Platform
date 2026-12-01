import java.util.*;

class Course {
    int id;
    String name;
    String instructor;
    int totalLessons;

    Course(int id, String name, String instructor, int totalLessons) {
        this.id = id;
        this.name = name;
        this.instructor = instructor;
        this.totalLessons = totalLessons;
    }

    void displayCourse() {
        System.out.println("\nCourse ID: " + id);
        System.out.println("Course Name: " + name);
        System.out.println("Instructor: " + instructor);
        System.out.println("Total Lessons: " + totalLessons);
    }
}

class Student {
    String name;
    ArrayList<Course> enrolledCourses = new ArrayList<>();
    HashMap<Integer, Integer> progress = new HashMap<>();

    Student(String name) {
        this.name = name;
    }

    void enrollCourse(Course course) {
        if (enrolledCourses.contains(course)) {
            System.out.println("Already enrolled!");
        } else {
            enrolledCourses.add(course);
            progress.put(course.id, 0);
            System.out.println("Successfully enrolled in " + course.name);
        }
    }

    void viewEnrolledCourses() {
        if (enrolledCourses.isEmpty()) {
            System.out.println("No courses enrolled yet.");
            return;
        }

        System.out.println("\n--- MY COURSES ---");

        for (Course c : enrolledCourses) {
            c.displayCourse();
            System.out.println("Completed Lessons: " + progress.get(c.id));
        }
    }

    void accessLessons(Course course) {
        if (!enrolledCourses.contains(course)) {
            System.out.println("Please enroll in this course first!");
            return;
        }

        Scanner sc = new Scanner(System.in);

        System.out.println("\nLessons of " + course.name);

        for (int i = 1; i <= course.totalLessons; i++) {
            System.out.println(i + ". Lesson " + i);
        }

        System.out.print("Enter lesson number to complete: ");
        int lesson = sc.nextInt();

        if (lesson < 1 || lesson > course.totalLessons) {
            System.out.println("Invalid lesson number!");
            return;
        }

        int completed = progress.get(course.id);

        if (lesson > completed) {
            progress.put(course.id, lesson);
            System.out.println("Lesson completed successfully!");
        } else {
            System.out.println("This lesson is already completed!");
        }

        System.out.println("Your progress: "
                + progress.get(course.id) + "/"
                + course.totalLessons);
    }
}

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Course> courses = new ArrayList<>();

        courses.add(new Course(1, "Java Programming", "Mr. Sharma", 5));
        courses.add(new Course(2, "Python Programming", "Ms. Verma", 4));
        courses.add(new Course(3, "Web Development", "Mr. Singh", 6));
        courses.add(new Course(4, "Data Structures", "Ms. Gupta", 5));
        courses.add(new Course(5, "Artificial Intelligence", "Mr. Kumar", 4));

        System.out.println("================================");
        System.out.println("       WELCOME TO LEARNHUB      ");
        System.out.println("      ONLINE LEARNING PLATFORM  ");
        System.out.println("================================");

        System.out.print("Enter your name: ");
        String studentName = sc.nextLine();

        Student student = new Student(studentName);

        int choice;

        do {
            System.out.println("\n========== MAIN MENU ==========");
            System.out.println("1. View All Courses");
            System.out.println("2. Search Course");
            System.out.println("3. Enroll in Course");
            System.out.println("4. Access Course Lessons");
            System.out.println("5. View My Courses");
            System.out.println("6. View Learning Progress");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.println("\n--- AVAILABLE COURSES ---");

                    for (Course c : courses) {
                        c.displayCourse();
                    }
                    break;

                case 2:
                    System.out.print("Enter course name to search: ");
                    String search = sc.nextLine();

                    boolean found = false;

                    for (Course c : courses) {
                        if (c.name.toLowerCase().contains(search.toLowerCase())) {
                            c.displayCourse();
                            found = true;
                        }
                    }

                    if (!found) {
                        System.out.println("Course not found!");
                    }
                    break;

                case 3:
                    System.out.print("Enter Course ID to enroll: ");
                    int enrollId = sc.nextInt();

                    boolean enrolled = false;

                    for (Course c : courses) {
                        if (c.id == enrollId) {
                            student.enrollCourse(c);
                            enrolled = true;
                            break;
                        }
                    }

                    if (!enrolled) {
                        System.out.println("Invalid Course ID!");
                    }
                    break;

                case 4:
                    System.out.print("Enter Course ID: ");
                    int courseId = sc.nextInt();

                    boolean available = false;

                    for (Course c : courses) {
                        if (c.id == courseId) {
                            student.accessLessons(c);
                            available = true;
                            break;
                        }
                    }

                    if (!available) {
                        System.out.println("Course not found!");
                    }
                    break;

                case 5:
                    student.viewEnrolledCourses();
                    break;

                case 6:
                    System.out.println("\n--- LEARNING PROGRESS ---");

                    for (Course c : student.enrolledCourses) {
                        int completed = student.progress.get(c.id);

                        double percentage =
                            (completed * 100.0) / c.totalLessons;

                        System.out.println(c.name + " : "
                                + String.format("%.2f", percentage) + "% completed");
                    }
                    break;

                case 7:
                    System.out.println("\nThank you for using LearnHub!");
                    System.out.println("Keep Learning, Keep Growing!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 7);

        sc.close();
    }
}
