
import java.util.*;
import java.util.stream.Collectors;

public class Catalog {

    private final Map<String, Course> courses = new HashMap<>();

    public void add(Course x) {
        if (courses.containsKey(x.getCode())) {
            throw new IllegalArgumentException("Курс с таким кодом уже существует");
        }

        courses.put(x.getCode(), x);
    }

    public Optional<Course> findByCode(String code) {
        return Optional.ofNullable(courses.get(code));
    }

    public boolean remove(String code) {
        return courses.remove(code) != null;
    }

    // Получение всех курсов
    public List<Course> getAll() {
        return new ArrayList<>(courses.values());
    }

    public List<String> titlesByTeacher(String teacher) {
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
