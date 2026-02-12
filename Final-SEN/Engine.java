package a1_2201140084;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Engine {
    private List<Doc> documents = new ArrayList<>();

    public int loadDocs(String dirname) {
        File hahacon = new File(dirname);
        File[] hahacha = hahacon.listFiles();
        if (hahacha == null) return 0;

        for (File huhu : hahacha) {
            if (huhu.isFile() && huhu.getName().endsWith(".txt")) {
                try (Scanner scan = new Scanner(huhu)) {
                    StringBuilder content = new StringBuilder();
                    while (scan.hasNextLine()) {
                        content.append(scan.nextLine()).append("\n");
                    }
                    documents.add(new Doc(content.toString().trim()));
                } catch (FileNotFoundException e) {
                    e.printStackTrace();
                }
            }
        }
        return documents.size();
    }

    public Doc[] getDocs() {
        return documents.toArray(new Doc[0]);
    }

    public List<Result> search(Query q) {
        List<Result> results = new ArrayList<>();

        for (Doc doc : documents) {
            List<Match> matches = q.matchAgainst(doc);
            if (!matches.isEmpty()) {
                results.add(new Result(doc, matches));
            }
        }

        results.sort(Result::compareTo);
        return results;
    }

    public String htmlResult(List<Result> results) {
        StringBuilder html = new StringBuilder();
        for (Result result : results) {
            html.append(result.htmlHighlight());
        }
        return html.toString().trim();
    }

    public void printDocumentNames() {
        System.out.println("Document names:");
        for (Doc doc : documents) {
            System.out.println(doc.getTitle());
        }
    }


}