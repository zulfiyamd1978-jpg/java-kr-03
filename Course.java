import java.util.Objects;

public class Course {
    private final String code;
    private final String title;
    private final String teacher;
    private final int credits;
    private final int students;

    public Course(String code, String title, String teacher, int credits, int students) {
        if (code == null || code.isBlank()) {
            throw new IllegalArgumentException("Код курса не может быть пустым");
        }
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Название курса не может быть пустым");
        }
        if (teacher == null || teacher.isBlank()) {
            throw new IllegalArgumentException("Имя преподавателя не может быть пустым");
        }
        if (credits < 1 || credits > 10) {
            throw new IllegalArgumentException("Количество кредитов должно быть от 1 до 10");
        }
        if (students < 0) {
            throw new IllegalArgumentException("Количество студентов не может быть отрицательным");
        }

        this.code = code;
        this.title = title;
        this.teacher = teacher;
        this.credits = credits;
        this.students = students;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getTeacher() {
        return teacher;
    }

    public int getCredits() {
        return credits;
    }

    public int getStudents() {
        return students;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Course)) return false;
        Course course = (Course) o;
        return Objects.equals(code, course.code);
    }

    @Override
    public int hashCode() {
        return Objects.hash(code);
    }

    @Override
    public String toString() {
        return String.format("Course{code='%s', title='%s', teacher='%s', credits=%d, students=%d}",
                code, title, teacher, credits, students);
    }
}
