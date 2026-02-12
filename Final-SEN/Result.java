package a1_2201140084;

import java.util.List;

public class Result implements Comparable<Result> {
    private Doc document;
    private List<Match> matches;

    public Result(Doc d, List<Match> matches) {
        this.document = d;
        this.matches = matches;
    }

    public Doc getDoc() {
        return document;
    }

    public List<Match> getMatches() {
        return matches;
    }

    public int getTotalFrequency() {
        int tongTanSuat = 0;
        for (Match match : matches) {
            tongTanSuat += match.getFreq();
        }
        return tongTanSuat;
    }

    public double getAverageFirstIndex() {
        if (matches.isEmpty()) {
            return 0;
        }

        int tongIndexDau = 0;
        for (Match match : matches) {
            tongIndexDau += match.getFirstIndex();
        }

        return (double) tongIndexDau / matches.size();
    }

    public String htmlHighlight() {
        StringBuilder htmlFile = new StringBuilder();

        htmlFile.append("<h3>");
        for (int i = 0; i < document.getTitle().size(); i++) {
            Word w = document.getTitle().get(i);
            boolean kiemTra = matches.stream()
                    .anyMatch(m -> m.getWord().getText().equalsIgnoreCase(w.getText()));

            if (kiemTra) {
                htmlFile.append(w.getPrefix())
                        .append("<u>")
                        .append(w.getText())
                        .append("</u>")
                        .append(w.getSuffix());
            } else {
                htmlFile.append(w.getPrefix())
                        .append(w.getText())
                        .append(w.getSuffix());
            }

            if (i < document.getTitle().size() - 1) {
                htmlFile.append(" ");
            }
        }
        htmlFile.append("</h3>");

        htmlFile.append("<p>");
        for (int i = 0; i < document.getBody().size(); i++) {
            Word word = document.getBody().get(i);
            boolean kiemTra = matches.stream()
                    .anyMatch(m -> m.getWord().getText().equalsIgnoreCase(word.getText()));

            if (kiemTra) {
                htmlFile.append(word.getPrefix())
                        .append("<b>")
                        .append(word.getText())
                        .append("</b>")
                        .append(word.getSuffix());
            } else {
                htmlFile.append(word.getPrefix())
                        .append(word.getText())
                        .append(word.getSuffix());
            }

            if (i < document.getBody().size() - 1) {
                htmlFile.append(" ");
            }
        }
        htmlFile.append("</p>");

        return htmlFile.toString();
    }

    @Override
    public int compareTo(Result o) {
        int matchCountCompar = Integer.compare(o.getMatches().size(), this.getMatches().size());
        if (matchCountCompar != 0) return matchCountCompar;

        int frequencyCompar = Integer.compare(o.getTotalFrequency(), this.getTotalFrequency());
        if (frequencyCompar != 0) return frequencyCompar;

        return Double.compare(this.getAverageFirstIndex(), o.getAverageFirstIndex());
    }

    public void printDocumentCount() {
        System.out.println("Total title loaded: " + document.getTitle().size());
    }
}