package eidip.uepa.a1;

public class Main {
    public static void main(String[] args) {
        IO.println("isPalindrome(\"anna\")    = " + RecursionStrings.isPalindrome("anna") + "   (erwartet: true)");
        IO.println("isPalindrome(\"rentner\") = " + RecursionStrings.isPalindrome("rentner") + "   (erwartet: true)");
        IO.println("isPalindrome(\"Anna\")    = " + RecursionStrings.isPalindrome("Anna") + "  (erwartet: false)");
        IO.println("isPalindrome(\"\")        = " + RecursionStrings.isPalindrome("") + "   (erwartet: true)");
        IO.println();
        IO.println("max({3, 9, -2, 7})     = " + RecursionStrings.max(new int[]{3, 9, -2, 7}) + "      (erwartet: 9)");
        IO.println("max({-5})              = " + RecursionStrings.max(new int[]{-5}) + "     (erwartet: -5)");
        IO.println("max({-8, -3, -10})     = " + RecursionStrings.max(new int[]{-8, -3, -10}) + "     (erwartet: -3)");
        IO.println();
        IO.println("compress(\"aaabcc\")     = " + RecursionStrings.compress("aaabcc") + " (erwartet: a3b1c2)");
        IO.println("compress(\"abab\")       = " + RecursionStrings.compress("abab") + " (erwartet: a1b1a1b1)");
        IO.println("compress(\"\")           = \"" + RecursionStrings.compress("") + "\"     (erwartet: \"\")");
    }
}
