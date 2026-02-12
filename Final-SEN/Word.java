package a1_2201140084;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Word {
    public static Set<String> stopWords = new HashSet<>();
    private String prefix;
    private String text;
    private String suffix;

    private Word(String prefix, String text, String suffix) {
        this.prefix = prefix;
        this.text = text;
        this.suffix = suffix;
    }

    public boolean isKeyword() {
        return !stopWords.contains(text.toLowerCase()) &&
                !text.isEmpty() &&
                !text.matches(".*\\d.*") &&
                text.matches("[a-zA-Z]+(-[a-zA-Z]+)*");
    }

    public String getPrefix() {
        return prefix;
    }

    public String getText() {
        return text;
    }

    public String getSuffix() {
        return suffix;
    }

    public static Word createWord(String rawText) {
        String text = rawText.trim();

        if (text.isEmpty()) {
            return new Word("", "", "");
        }

        int n = text.length();
        boolean containsDigit = text.matches(".*\\d.*");

        if (containsDigit) {
            return new Word("", text, "");
        }

        String prefix = "";
        String suffix = "";
        int batdau = 0;
        int ketthuc = n - 1;

        while (batdau < n && !Character.isLetter(text.charAt(batdau))) {
            batdau++;
        }

        while (ketthuc >= 0 && !Character.isLetter(text.charAt(ketthuc))) {
            ketthuc--;
        }

        if (batdau > 0) {
            prefix = text.substring(0, batdau);
        }

        if (ketthuc < n - 1) {
            suffix = text.substring(ketthuc + 1);
        }

        if (batdau <= ketthuc) {
            text = text.substring(batdau, ketthuc + 1);
        } else {
            text = "";
        }

        if (text.endsWith("'s") || text.endsWith("'d")) {
            suffix = text.substring(text.length() - 2) + suffix;
            text = text.substring(0, text.length() - 2);
        }

        if (text.isEmpty() || text.matches(".*\\d.*") || !text.matches("[a-zA-Z]+(-[a-zA-Z]+)*")) {
            return new Word("", rawText, "");
        }

        return new Word(prefix, text, suffix);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Word tu = (Word) o;
        return text.equalsIgnoreCase(tu.text);
    }

    @Override
    public String toString() {
        return prefix + text + suffix;
    }

    public static boolean loadStopWords(String fileName) {
        try (Scanner scan = new Scanner(new File(fileName))) {
            while (scan.hasNextLine()) {
                stopWords.add(scan.nextLine().trim().toLowerCase());
            }
            return true;
        } catch (FileNotFoundException e) {
            return false;
        }
    }

    public void printWordDetails() {
        System.out.println("Word details:");
        System.out.println("Prefix: " + prefix);
        System.out.println("Text: " + text);
        System.out.println("Suffix: " + suffix);
    }
}
