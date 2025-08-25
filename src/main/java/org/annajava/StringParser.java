package org.annajava;

public class StringParser {
    public int countWords(String input){
        if (input == null || input.isEmpty()) return 0;
        String regex = "\\s+";
        return input.trim().split(regex).length;
    }

    public String sanitizeString(String input, String clue){
        if(input == null || input.trim().isEmpty()) return "";
        String regex = "\\s+";
        if(clue == null) clue = "";
        return String.join(clue, input.trim().split(regex));
    }

    public int countChars(String input){
        if (input == null || input.isEmpty()) return 0;
        String regex = "";
        StringParser s = new StringParser();
        String str = s.sanitizeString(input, null);
        return str.split(regex).length;
    }

//    public static void main(String[] args){
//        StringParser s = new StringParser();
//        int count = s.countChars("a   s\t\t\t  b k\n  d");
//        System.out.println(count);
//    }
}
