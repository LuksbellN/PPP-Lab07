package model;

import visitor.DocumentElementVisitor;

public abstract class DocumentElement {
    public abstract void accept(DocumentElementVisitor visitor);
}
