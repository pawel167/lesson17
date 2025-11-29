package task1;

public class Practicum {
    static void main(String[] args) {

        String start = "Привет! Меня зовут ";

        StringBuilder hello = new StringBuilder(start);
        hello.append("Артём");
        hello.append(". Я из города ");
        hello.append("Зеленодольск");



        String asString = start + hello.toString();
        System.out.println(asString);
    }
}