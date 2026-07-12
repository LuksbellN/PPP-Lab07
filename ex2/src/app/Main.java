package app;

import model.Document;
import model.Image;
import model.Paragraph;
import model.Table;
import visitor.HtmlExportVisitor;
import visitor.PdfExportVisitor;
import visitor.WordCountVisitor;

public class Main {
    public static void main(String[] args) {
        Document document = new Document();
        document.addElement(new Paragraph(
                "O padrão Visitor separa os dados das operações."
        ));
        document.addElement(new Image(
                "visitor.png",
                "Diagrama do padrão Visitor"
        ));
        document.addElement(new Table(new String[][] {
                {"Recurso", "Status"},
                {"Exportação HTML", "Pronta"},
                {"Exportação PDF", "Pronta"}
        }));

        HtmlExportVisitor htmlVisitor = new HtmlExportVisitor();
        document.accept(htmlVisitor);
        System.out.println("HTML:\n" + htmlVisitor.getResult());

        PdfExportVisitor pdfVisitor = new PdfExportVisitor();
        document.accept(pdfVisitor);
        System.out.println("\nPDF (representação simplificada):\n" + pdfVisitor.getResult());

        WordCountVisitor wordCountVisitor = new WordCountVisitor();
        document.accept(wordCountVisitor);
        System.out.println("\nQuantidade de palavras: "
                + wordCountVisitor.getWordCount());
    }
}
