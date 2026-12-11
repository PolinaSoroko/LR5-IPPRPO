package by.edu.example.taskmanager.service;

import by.edu.example.taskmanager.exception.InvalidTaskPriorityException;
import by.edu.example.taskmanager.model.TaskPriority;
import org.springframework.stereotype.Component;

import java.util.Locale;

/**
 * Разбирает текстовое значение приоритета из внешнего запроса в {@link TaskPriority}.
 *
 * <p>Регистр и пробелы по краям игнорируются. Некорректное значение не подменяется
 * приоритетом по умолчанию: вызывающий код получает {@link InvalidTaskPriorityException}
 * с исходной причиной.
 */
@Component
public class TaskPriorityParser {

    /**
     * Преобразует строку в приоритет без учёта регистра и локали системы.
     *
     * @param rawValue значение параметра запроса; может быть {@code null}
     * @return найденный приоритет или {@code null}, если параметр не передан
     * @throws InvalidTaskPriorityException если значение не является допустимым приоритетом;
     *         причина ({@link IllegalArgumentException}) сохраняется в {@code getCause()}
     */
    public TaskPriority parse(String rawValue) {
        if (rawValue == null) {
            return null;
        }
        try {
            return TaskPriority.valueOf(rawValue.trim().toUpperCase(Locale.ROOT));
        } catch (IllegalArgumentException cause) {
            throw new InvalidTaskPriorityException(rawValue, cause);
        }
    }
}
