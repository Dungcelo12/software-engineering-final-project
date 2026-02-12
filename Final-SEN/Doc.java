package a1_2201140084;

import java.util.ArrayList;
import java.util.List;

public class Doc {
    private List<Word> title;
    private List<Word> body;

    public Doc(String content) {
        String[] lines = content.split("\n");
        title = chiaTu(lines[0]);
        body = lines.length > 1 ? chiaTu(lines[1]) : new ArrayList<>();
    }

    private List<Word> chiaTu(String text) {
        List<Word> words = new ArrayList<>();
        String[] rawWords = text.split("\\s+");
        for (String rawWord : rawWords) {
            words.add(Word.createWord(rawWord));
        }
        return words;
    }

    public List<Word> getTitle() {
        return title;
    }

    public List<Word> getBody() {
        return body;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Doc doc = (Doc) o;
        return title.equals(doc.title) && body.equals(doc.body);
    }

    public void printTitleLength() {
        System.out.println("Title length: " + title.size());
    }

    public void clearBody() {
        body.clear();
        System.out.println("Body cleared.");
    }
}