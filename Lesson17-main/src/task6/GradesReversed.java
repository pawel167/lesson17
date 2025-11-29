package task6;

import java.util.ArrayList;
import java.util.List;
public class GradesReversed {

    private String gradeStringToInt(String grade) {
        return switch (grade) {
            case "Безупречно" -> "5";
            case "Потрясающе" -> "4";
            case "Восхитительно" -> "3";
            case "Прекрасно" -> "2";
            default -> "1";
        };
    }

    public String serializeGrades(String[] grades) {
        List<String> records = new ArrayList<>();

        for (String grade : grades) {
            String[] parts = grade.split(" ");

            String name = parts[0].toLowerCase();
            String surname = parts[1].toLowerCase();
            String subject = parts[2].toLowerCase();
            String gradeText = gradeStringToInt(parts[4]);

            String record = String.join(",", name, surname, subject, gradeText);
            records.add(record);
        }

        return String.join(";", records);
    }
}