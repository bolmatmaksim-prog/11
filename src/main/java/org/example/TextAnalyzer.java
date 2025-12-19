package org.example;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class TextAnalyzer {
    private String content;
    private int lineCount;
    private int charCount;

    public TextAnalyzer(String filePath) throws IOException {
        Path path = Paths.get(filePath);
        if (!Files.exists(path)) {
            throw new IOException("Файл не найден: " + filePath);
        }
        this.content = Files.readString(path);
        analyze();
    }

    private void analyze() {
        lineCount = content.split("\r?\n").length;
        charCount = content.length();
    }

    public int getLineCount() {
        return lineCount;
    }
    public int getCharCount() {
        return charCount;
    }
}