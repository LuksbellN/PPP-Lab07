package visitor;

import model.Image;
import model.Paragraph;
import model.Table;

public class WordCountVisitor implements DocumentElementVisitor {
    private int wordCount;

    @Override
    public void visit(Paragraph paragraph) {
        wordCount += countWords(paragraph.getText());
    }

    @Override
    public void visit(Image image) {
        // Imagens não possuem palavras no conteúdo do documento.
    }

    @Override
    public void visit(Table table) {
        for (String[] row : table.getCells()) {
            for (String cell : row) {
                wordCount += countWords(cell);
            }
        }
    }

    public int getWordCount() {
        return wordCount;
    }

    private int countWords(String text) {
        String trimmedText = text.trim();
        if (trimmedText.isEmpty()) {
            return 0;
        }
        return trimmedText.split("\\s+").length;
    }
}
