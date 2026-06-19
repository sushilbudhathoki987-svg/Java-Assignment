class Course {
    private String title;
    private String duration;
    private String instructor;

    Course(String title, String duration, String instructor) {
        this.title = title;
        this.duration = duration;
        this.instructor = instructor;
    }

    String getTitle() {
        return title;
    }

    void setTitle(String title) {
        this.title = title;
    }

    String getDuration() {
        return duration;
    }

    void setDuration(String duration) {
        this.duration = duration;
    }

    String getInstructor() {
        return instructor;
    }

    void setInstructor(String instructor) {
        this.instructor = instructor;
    }

    void getCourseInfo() {
        System.out.println(title + " (" + duration + ") taught by " + instructor);
    }
}

class LiveCourse extends Course {
    private String scheduleTime;

    LiveCourse(String title, String duration, String instructor, String scheduleTime) {
        super(title, duration, instructor);
        this.scheduleTime = scheduleTime;
    }

    @Override
    void getCourseInfo() {
        System.out.println(getTitle() + " (" + getDuration() + ") - Live with " + getInstructor() + " at " + scheduleTime);
    }
}

class RecordedCourse extends Course {
    private int videoCount;

    RecordedCourse(String title, String duration, String instructor, int videoCount) {
        super(title, duration, instructor);
        this.videoCount = videoCount;
    }

    @Override
    void getCourseInfo() {
        System.out.println(getTitle() + " (" + getDuration() + ") - Self-paced with " + videoCount + " videos by " + getInstructor());
    }
}

public class CoursePortal {
    public static void main(String[] args) {
        Course[] courses = {
            new LiveCourse("Intro to Data Structures", "6 weeks", "Dr. Anika Rao", "Mondays 6PM"),
            new RecordedCourse("Mastering React", "10 hours", "Dev Patel", 42)
        };

        for (Course course : courses) {
            course.getCourseInfo();
        }
    }
}
