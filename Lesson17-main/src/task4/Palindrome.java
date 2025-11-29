package task4;

public class Palindrome {

    public boolean isPalindromeWord(String str) {
        return str.contentEquals(new StringBuilder(str).reverse());
    }
}