package com.alan.leetcoding.database;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import java.io.IOException;
import java.net.URISyntaxException;
import java.nio.file.Path;
import java.nio.file.Paths;
import org.jsoup.nodes.Element;
import java.net.URI;


public class ImportCompanyProblems {
    public static void main(String[] args) {
        Path path = Paths.get("src/main/resources/Company/Microsoft - LeetCode.htm");
        Document html = null;
        try {
            html = Jsoup.parse(path, "UTF-8");
        } catch (IOException error) {
            System.out.println(String.format("Error when trying to open %s", path));
            error.printStackTrace();
        }
        for (Element question : html.select("a.group[id]")) {
            System.out.println(question.select("div.ellipsis").text());
            System.out.println(question.select("p").text());
            String withQueryStr = question.attribute("href").getValue();
            URI withQuery = null;
            try {
                withQuery = new URI(withQueryStr);
                System.out.println(new URI(withQuery.getScheme(), withQuery.getAuthority(), withQuery.getPath(), null, null));
            } catch (URISyntaxException error) {
                System.out.println(String.format("Error when trying to convert %s to a URI", withQueryStr));
                error.printStackTrace();
            }
            System.out.println();
        }


    }
}
