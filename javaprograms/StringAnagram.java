void main() {
    String str1 = "listen";
    String str2 = "silent";

    if (areAnagrams(str1, str2)) {
        IO.println(str1 + " and " + str2 + " are anagrams.");
    } else {
        IO.println(str1 + " and " + str2 + " are not anagrams.");
    }
}

private static boolean areAnagrams(String str1, String str2) {
    // Convert strings to lowercase and remove spaces
    str1 = str1.toLowerCase().replace(" ", "");
    str2 = str2.toLowerCase().replace(" ", "");

    // If lengths are different, they can't be anagrams
    if (str1.length() != str2.length()) {
        return false;
    }
    Map<Character, Integer> charMap = new HashMap<>();
    for (int i = 0; i < str1.length(); i++) {
        char c = str1.charAt(i);
        charMap.put(c, charMap.getOrDefault(c, 0) + 1);
    }
    for (int i = 0; i < str2.length(); i++) {
        char c = str2.charAt(i);
        if (charMap.containsKey(c)) {
            charMap.put(c, charMap.get(c) - 1);
        }
    }
    Set<Character> keys = charMap.keySet();
    for (Character c : keys) {
        if (charMap.get(c) != 0) {
            return false;
        }
    }
    return true;
}
