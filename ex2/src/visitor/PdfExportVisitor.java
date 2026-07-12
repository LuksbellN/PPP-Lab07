package visitor;

import model.Image;
import model.Paragraph;
import model.Table;

public class PdfExportVisitor implements DocumentElementVisitor {
    private final StringBuilder content = new StringBuilder();

    @Override
    public void visit(Paragraph paragraph) {
        content.append("PARÁGRAFO: ")
                .append(paragraph.getText())
                .append("\n");
    }

    @Override
    public void visit(Image image) {
        content.append("IMAGEM: ")
                .append(image.getSource())
                .append(" (")
                .append(image.getDescription())
                .append(")\n");
    }

    @Override
    public void visit(Table table) {
        content.append("TABELA:\n");
        for (String[] row : table.getCells()) {
            content.append("  | ");
            for (String cell : row) {
                content.append(cell).append(" | ");
            }
            content.append("\n");
        }
    }

    public String getResult() {
        return content.toString().trim();
    }
}
