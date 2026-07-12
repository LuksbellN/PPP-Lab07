package model;

import visitor.DocumentElementVisitor;

public class Table extends DocumentElement {
    private final String[][] cells;

    public Table(String[][] cells) {
        this.cells = cells;
    }

    public String[][] getCells() {
        return cells;
    }

    @Override
    public void accept(DocumentElementVisitor visitor) {
        visitor.visit(this);
    }
}
