import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class Catalog {
    private final Map<String, Course> courses = new HashMap<>();

    public void add(Course x) {
        if (x == null) {
            throw new IllegalArgumentException("Курс не может быть null");
        }
        if (courses.containsKey(x.getCode())) {
            throw new IllegalArgumentException("Курс с кодом " + x.getCode() + " уже существует");
        }
        courses.put(x.getCode(), x);
    }

    public Optional<Course> findByCode(String code) {
        if (code == null) {
            return Optional.empty();
        }
        return Optional.ofNullable(courses.get(code));
    }

    public boolean remove(String code) {
        if (code == null) {
            return false;
        }
        return courses.remove(code) != null;
    }

    public List<Course> getAll() {
        return new ArrayList<>(courses.values());
    }

    public List<String> titlesByTeacher(String teacher) {
        if (teacher == null) {
            return List.of();
        }
        return courses.values().stream()
                .filter(c -> c.getTeacher().equals(teacher))
                .sorted(Comparator.comparingInt(Course::getStudents).reversed())
                .map(Course::getTitle)
                .collect(Collectors.toList());
    }

    public Map<Integer, List<Course>> groupByCredits() {
        return courses.values().stream()
                .collect(Collectors.groupingBy(Course::getCredits));
    }
}
