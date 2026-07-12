package model;

import visitor.DocumentElementVisitor;

public class Image extends DocumentElement {
    private final String source;
    private final String description;

    public Image(String source, String description) {
        this.source = source;
        this.description = description;
    }

    public String getSource() {
        return source;
    }

    public String getDescription() {
        return description;
    }

    @Override
    public void accept(DocumentElementVisitor visitor) {
        visitor.visit(this);
    }
}
