package task1;

/**
 * Відвідувач, який підраховує загальну заробітну плату всіх викладачів.
 */
public class SalarySumVisitor implements UniversityVisitor {
    private double totalSalary = 0;

    @Override
    public void visit(Student student) {}

    @Override
    public void visit(Teacher teacher) {
        totalSalary += teacher.getSalary();
    }

    @Override
    public void visit(Department department) {}

    @Override
    public void visit(University university) {}

    public double getTotalSalary() {
        return totalSalary;
    }
}
