package task1;

/**
 * Клас, що представляє студента університету.
 */
public class Student implements UniversityElement {
    private final String name;

    public Student(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    @Override
    public void accept(UniversityVisitor visitor) {
        visitor.visit(this);
    }
}
