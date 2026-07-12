package visitor;

import model.Image;
import model.Paragraph;
import model.Table;

public class HtmlExportVisitor implements DocumentElementVisitor {
    private final StringBuilder html = new StringBuilder();

    @Override
    public void visit(Paragraph paragraph) {
        html.append("  <p>")
                .append(escape(paragraph.getText()))
                .append("</p>\n");
    }

    @Override
    public void visit(Image image) {
        html.append("  <img src=\"")
                .append(escape(image.getSource()))
                .append("\" alt=\"")
                .append(escape(image.getDescription()))
                .append("\">\n");
    }

    @Override
    public void visit(Table table) {
        html.append("  <table>\n");
        for (String[] row : table.getCells()) {
            html.append("    <tr>");
            for (String cell : row) {
                html.append("<td>")
                        .append(escape(cell))
                        .append("</td>");
            }
            html.append("</tr>\n");
        }
        html.append("  </table>\n");
    }

    public String getResult() {
        return "<article>\n" + html + "</article>";
    }

    private String escape(String value) {
        return value.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;");
    }
}
