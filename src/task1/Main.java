package task1;

/**
 * Демонстрація роботи моделі університету з використанням патерну Visitor.
 */
public class Main {
    public static void main(String[] args) {

        // Створення університету та кафедр
        University uni = new University("National Technical University of Ukraine “Igor Sikorsky Kyiv Polytechnic Institute”");

        Department cs = new Department("Computer Engineering");
        cs.add(new Teacher("Dr. Zhabin", 2500));
        cs.add(new Student("Ruslana"));
        cs.add(new Student("Daria"));

        Department math = new Department("Informatics and computer technology");
        math.add(new Teacher("Dr. Sergienko", 2300));
        math.add(new Student("Annie"));

        uni.add(cs);
        uni.add(math);
        uni.add(new Teacher("Rector", 5000));

        // Підрахунок студентів
        StudentCountVisitor countVisitor = new StudentCountVisitor();
        uni.accept(countVisitor);
        System.out.println("Total students: " + countVisitor.getCount());

        // Підрахунок зарплати викладачів
        SalarySumVisitor salaryVisitor = new SalarySumVisitor();
        uni.accept(salaryVisitor);
        System.out.println("Total salary: " + salaryVisitor.getTotalSalary());

        // Відображення структури університету
        System.out.println("\nUniversity structure:");
        DisplayStructureVisitor displayVisitor = new DisplayStructureVisitor();
        uni.accept(displayVisitor);
    }
}
