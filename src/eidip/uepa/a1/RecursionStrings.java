package eidip.uepa.a1;

public class RecursionStrings {

    /**
     * Prüft rekursiv, ob s ein Palindrom ist (Groß-/Kleinschreibung zählt).
     * Keine Schleifen erlaubt!
     */
    public static boolean isPalindrome(String s) {
        if (s.length() <= 1) {
            return true;
        }
        if (s.charAt(0) != s.charAt(s.length() - 1)) {
            return false;
        }
        return isPalindrome(s.substring(1, s.length() - 1));
    }

    /**
     * Liefert rekursiv das größte Element von arr (arr hat mindestens ein Element).
     * Keine Schleifen erlaubt!
     */
    public static int max(int[] arr) {
        return max(arr, 0);
    }

    private static int max(int[] arr, int from) {
        if (from == arr.length - 1) {
            return arr[from];
        }
        return Math.max(arr[from], max(arr, from + 1));
    }

    /**
     * Lauflängenkodierung: "aaabcc" -> "a3b1c2", "" -> "".
     * Schleifen erlaubt.
     */
    public static String compress(String s) {
        String result = "";
        int i = 0;
        while (i < s.length()) {
            char c = s.charAt(i);
            int count = 0;
            while (i < s.length() && s.charAt(i) == c) {
                count++;
                i++;
            }
            result += c + "" + count;
        }
        return result;
    }

    // Alternative zu compress: eine Schleife, Zähler zurücksetzen bei Wechsel
    // public static String compress(String s) {
    //     if (s.isEmpty()) return "";
    //     String result = "";
    //     int count = 1;
    //     for (int i = 1; i < s.length(); i++) {
    //         if (s.charAt(i) == s.charAt(i - 1)) {
    //             count++;
    //         } else {
    //             result += s.charAt(i - 1) + "" + count;
    //             count = 1;
    //         }
    //     }
    //     return result + s.charAt(s.length() - 1) + count;
    // }
}
