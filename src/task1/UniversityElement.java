package task1;

/**
 * Базовий інтерфейс для всіх елементів університету.
 * Кожен елемент повинен вміти приймати відвідувача.
 */
public interface UniversityElement {
    /**
     * Приймає відвідувача для виконання певної операції.
     * @param visitor об’єкт, який реалізує потрібну дію
     */
    void accept(UniversityVisitor visitor);
}
