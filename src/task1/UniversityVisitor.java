package task1;

/**
 * Інтерфейс відвідувача, який описує дії для кожного типу елемента університету.
 */
public interface UniversityVisitor {
    void visit(Student student);
    void visit(Teacher teacher);
    void visit(Department department);
    void visit(University university);
}
