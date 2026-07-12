package visitor;

import model.Image;
import model.Paragraph;
import model.Table;

public interface DocumentElementVisitor {
    void visit(Paragraph paragraph);

    void visit(Image image);

    void visit(Table table);
}
