package task3;

public class FindRepeats {
    int numberOfRepeats(String text, String substring) {
        int count = 0;

        var sb = new StringBuilder(text);
        int index = sb.indexOf(substring);
        while (index != -1) {
            count++;
            sb.delete(0, index + substring.length());
            index = sb.indexOf(substring);
        }
        return count;
    }
}