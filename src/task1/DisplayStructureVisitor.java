package task1;

/**
 * Відвідувач, який відображає ієрархічну структуру університету.
 */
public class DisplayStructureVisitor implements UniversityVisitor {
    private int indentLevel = 0;

    private void indent() {
        System.out.print("  ".repeat(indentLevel));
    }

    @Override
    public void visit(Student student) {
        indent();
        System.out.println("- Student: " + student.getName());
    }

    @Override
    public void visit(Teacher teacher) {
        indent();
        System.out.println("- Teacher: " + teacher.getName() + " (Salary: " + teacher.getSalary() + ")");
    }

    @Override
    public void visit(Department department) {
        indent();
        System.out.println("Department: " + department.getName());
        indentLevel++;
    }

    @Override
    public void visit(University university) {
        indent();
        System.out.println("University: " + university.getName());
        indentLevel++;
    }
}
