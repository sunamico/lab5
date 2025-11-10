package task1;

import java.util.ArrayList;
import java.util.List;

/**
 * Клас, що представляє кафедру університету.
 * Може містити викладачів, студентів або інші підрозділи.
 */
public class Department implements UniversityElement {
    private final String name;
    private final List<UniversityElement> elements = new ArrayList<>();

    public Department(String name) {
        this.name = name;
    }

    public void add(UniversityElement element) {
        elements.add(element);
    }

    public String getName() {
        return name;
    }

    public List<UniversityElement> getElements() {
        return elements;
    }

    @Override
    public void accept(UniversityVisitor visitor) {
        visitor.visit(this);
        for (UniversityElement e : elements) {
            e.accept(visitor);
        }
    }
}
