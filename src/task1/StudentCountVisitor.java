package task1;

/**
 * Відвідувач, який підраховує кількість студентів у структурі університету.
 */
public class StudentCountVisitor implements UniversityVisitor {
    private int count = 0;

    @Override
    public void visit(Student student) {
        count++;
    }

    @Override
    public void visit(Teacher teacher) {}

    @Override
    public void visit(Department department) {}

    @Override
    public void visit(University university) {}

    public int getCount() {
        return count;
    }
}
