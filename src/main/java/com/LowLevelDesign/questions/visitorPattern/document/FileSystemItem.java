package com.LowLevelDesign.questions.visitorPattern.document;

public abstract class FileSystemItem {
    protected String name;

    public FileSystemItem(String itemName) {
        this.name = itemName;
    }

    public String getName() {
        return name;
    }

    public abstract void accept(FileSystemVisitor visitor);
}
