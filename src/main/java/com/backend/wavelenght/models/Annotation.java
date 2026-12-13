package com.backend.wavelenght.models;

import com.backend.wavelenght.storage.IStorageItem;
import java.util.Objects;
import java.util.UUID;

public class Annotation extends StorageItem {
    private static final long serialVersionUID = 1L;
    private String content;
    private String title;

    public Annotation(UUID owner, String content, String title) {
        this(UUID.randomUUID(), owner, content, title);
    }
    public Annotation(UUID id, UUID owner, String content, String title) {
        super(id, owner);
        setContent(content);
        setTitle(title);
    }
    public Annotation(Annotation source) {
        super(source);
        setContent(source.getContent());
        setTitle(source.getTitle());
    }
    public String getContent() { return content; }
    public Annotation setContent(String content) {
        Objects.requireNonNull(content);
        if (content.length() > 1000) throw new IllegalArgumentException("Annotation exceeds 1000 characters");
        this.content = content;
        return this;
    }
    public String getTitle() { return title; }
    public Annotation setTitle(String title) {
        this.title = Objects.requireNonNull(title);
        return this;
    }

    @Override public String getType() { return "Annotation"; }
    @Override public Annotation update() { super.update(); return this; }
    @Override public Annotation setOwner(UUID owner) { super.setOwner(owner); return this; }

    @Override
    public Annotation restoreFrom(IStorageItem source) {
        validateRestore(source);
        if (!(source instanceof Annotation typed)) {
            throw new IllegalArgumentException("Expected Annotation");
        }
        Annotation copy = new Annotation(typed);
        content = copy.content;
        title = copy.title;
        restoreMetadata(copy);
        return this;
    }
}
