package com.alan.leetcoding.database;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import java.nio.file.Path;
import java.nio.file.Paths;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import static com.alan.tools.StaticMethods.traceIfException;
import java.nio.file.Files;
import java.util.List;
import java.util.stream.Collectors;


public class ImportAllProblems {
    private static void importAllProblemsPage(Path filePath) {
        Document document = traceIfException(() -> Jsoup.parse(filePath, "UTF-8"));
        Elements rows = document.getElementsByAttributeValue("role", "row");
        for (int rowI = 1; rowI < rows.size(); rowI++) {
            Element row = rows.get(rowI);
            Element link = row.child(1);
            for (int i = 0; i < 5; i++) {
                link = link.child(0);
            }
            int id = Integer.parseInt(link.ownText().split("\\.")[0]);
            String url = link.attribute("href").getValue();
            System.out.println(id);
        }
    }
    private static void importAllProblems() {
        Path folderPath = Paths.get("input", "all-problems");
        List<Path> paths = traceIfException(() ->
            Files.walk(folderPath, 1)
                .filter((path) -> Files.isRegularFile(path))
                .collect(Collectors.toList())
        );
        for (Path path : paths) {
            importAllProblemsPage(path);
        }
    }
    public static void main(String[] args) {
        importAllProblems();
    }
}
