import java.util.HashMap;

public class anagram {
    public static void main(String[] args) {
        
    }

    public static boolean isAnagram(String s, String t) {
       if (s.length() != t.length()) {
        return false;
       }

       HashMap<Character, Integer> map1 = new HashMap<>();
       HashMap<Character, Integer> map2 = new HashMap<>();
       for (int i = 0; i < s.length(); i++) {
        map1.put(s.charAt(i), map1.getOrDefault(s.charAt(i), 0) + 1);
       }

       for (int i = 0; i < t.length(); i++) {
        map2.put(t.charAt(i), map2.getOrDefault(t.charAt(i), 0) + 1);
       }

       return map1.equals(map2);

    //    for (int i = 0; i < s.length(); i++) {
    //     if (map1.getOrDefault(s.charAt(i), 0) != map2.getOrDefault(s.charAt(i), 0)) {
    //         return false;
    //     }
    //    }

    //    return true;
    }

    //  public static boolean isAnagram(String s, String t) {
    //    if (s.length() != t.length()) {
    //     return false;
    //    }
    //     for (int i = 0; i < s.length(); i++) {
    //         char a = s.charAt(i);
    //         if (letterCount(s, a) != letterCount(t, a)) {
    //             return false;
    //         }
    //     }
    //     return true;
    // }

    // public static int letterCount(String a, char b) {
    //     int count = 0;
    //     for (int i = 0; i < a.length(); i++) {
    //         if (a.charAt(i) == b) {
    //             count++;
    //         }
    //     }
    //     return count;
    // }
}
