package a1_2201140084;

import java.util.ArrayList;
import java.util.List;

public class Query {
    private List<Word> keywords;

    public Query(String searchPhrase) {
        keywords = new ArrayList<>();
        String[] ws = searchPhrase.split(" ");
        for (String w : ws) {
            Word kw = Word.createWord(w);
            if (kw.isKeyword()) {
                keywords.add(kw);
            }
        }
    }

    public List<Word> getKeywords() {
        return keywords;
    }

    public List<Match> matchAgainst(Doc d) {
        List<Match> matches = new ArrayList<>();
        List<Word> docWords = new ArrayList<>();
        docWords.addAll(d.getTitle());
        docWords.addAll(d.getBody());

        for (Word kw : keywords) {
            int tansuat = 0;
            int indexDauTien = -1;

            for (int i = 0; i < docWords.size(); i++) {
                if (docWords.get(i).getText().equalsIgnoreCase(kw.getText())) {
                    tansuat++;
                    if (indexDauTien == -1) {
                        indexDauTien = i;
                    }
                }
            }

            if (tansuat > 0) {
                matches.add(new Match(d, kw, tansuat, indexDauTien));
            }
        }

        matches.sort(Match::compareTo);
        return matches;
    }

    public void printKeywords() {
        System.out.println("Keywords in query:");
        for (Word kw : keywords) {
            System.out.println(kw.getText());
        }
    }
}
