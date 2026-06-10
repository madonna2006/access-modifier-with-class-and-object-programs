// Q7: Online Learning Platform - Course, LiveCourse, RecordedCourse, CertificationCourse

class Course {
    private String courseId;
    private String title;
    private String instructor;
    private double price;

    public Course(String courseId, String title, String instructor, double price) {
        this.courseId = courseId;
        this.title = title;
        this.instructor = instructor;
        this.price = price;
    }

    public String getCourseId() { return courseId; }
    public String getTitle() { return title; }
    public String getInstructor() { return instructor; }
    public double getPrice() { return price; }

    public void displayCourseBenefits() {
        System.out.println("General course benefits available.");
    }

    public void displayCourseInfo() {
        System.out.println("Course ID  : " + courseId);
        System.out.println("Title      : " + title);
        System.out.println("Instructor : " + instructor);
        System.out.println("Price      : Rs." + price);
    }
}

class LiveCourse extends Course {
    private String schedule;
    private int maxStudents;

    public LiveCourse(String courseId, String title, String instructor, double price,
                      String schedule, int maxStudents) {
        super(courseId, title, instructor, price);
        this.schedule = schedule;
        this.maxStudents = maxStudents;
    }

    @Override
    public void displayCourseBenefits() {
        System.out.println("Live Course Benefits:");
        System.out.println("  - Real-time interaction with instructor");
        System.out.println("  - Live Q&A sessions");
        System.out.println("  - Schedule: " + schedule);
        System.out.println("  - Limited to " + maxStudents + " students for personalized attention");
    }

    @Override
    public void displayCourseInfo() {
        super.displayCourseInfo();
        System.out.println("Type       : Live | Schedule: " + schedule + " | Max Students: " + maxStudents);
    }
}

class RecordedCourse extends Course {
    private int totalHours;
    private boolean lifetimeAccess;

    public RecordedCourse(String courseId, String title, String instructor, double price,
                          int totalHours, boolean lifetimeAccess) {
        super(courseId, title, instructor, price);
        this.totalHours = totalHours;
        this.lifetimeAccess = lifetimeAccess;
    }

    @Override
    public void displayCourseBenefits() {
        System.out.println("Recorded Course Benefits:");
        System.out.println("  - Learn at your own pace");
        System.out.println("  - " + totalHours + " hours of content");
        System.out.println("  - " + (lifetimeAccess ? "Lifetime access" : "1-year access"));
        System.out.println("  - Downloadable resources");
    }

    @Override
    public void displayCourseInfo() {
        super.displayCourseInfo();
        System.out.println("Type       : Recorded | Hours: " + totalHours
                + " | Lifetime Access: " + lifetimeAccess);
    }
}

class CertificationCourse extends Course {
    private String certificationBody;
    private boolean includesExam;

    public CertificationCourse(String courseId, String title, String instructor, double price,
                                String certificationBody, boolean includesExam) {
        super(courseId, title, instructor, price);
        this.certificationBody = certificationBody;
        this.includesExam = includesExam;
    }

    @Override
    public void displayCourseBenefits() {
        System.out.println("Certification Course Benefits:");
        System.out.println("  - Industry-recognized certificate from " + certificationBody);
        System.out.println("  - " + (includesExam ? "Includes proctored exam" : "Portfolio-based certification"));
        System.out.println("  - Boosts career prospects");
        System.out.println("  - Shareable on LinkedIn");
    }

    @Override
    public void displayCourseInfo() {
        super.displayCourseInfo();
        System.out.println("Type       : Certification | Body: " + certificationBody
                + " | Exam Included: " + includesExam);
    }
}

public class Q7_OnlineLearning {
    public static void main(String[] args) {
        Course[] courses = {
            new LiveCourse("C001", "Java Masterclass", "Dr. Alice", 4999, "Mon/Wed/Fri 7PM", 30),
            new RecordedCourse("C002", "Python for Data Science", "Bob Trainer", 2999, 42, true),
            new CertificationCourse("C003", "AWS Cloud Practitioner", "CloudGuru", 8999, "Amazon AWS", true)
        };

        for (Course course : courses) {
            course.displayCourseInfo();
            course.displayCourseBenefits(); // polymorphism
            System.out.println();
        }
    }
}
