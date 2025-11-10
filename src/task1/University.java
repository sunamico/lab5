package task1;

import java.util.ArrayList;
import java.util.List;

/**
 * Клас, що представляє університет.
 * Може містити кафедри, викладачів і студентів.
 */
public class University implements UniversityElement {
    private final String name;
    private final List<UniversityElement> elements = new ArrayList<>();

    public University(String name) {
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
