package com.LowLevelDesign.questions.visitorPattern.document;

interface FileSystemVisitor {
    void visit(TextFile file);
    void visit(ImageFile file);
    void visit(VideoFile file);
}
