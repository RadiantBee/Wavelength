package com.backend.wavelength.viewers;

import com.backend.wavelength.models.Annotation;
import java.util.Objects;

public class AnnotationInterfaceItem extends InterfaceItem {
    private Annotation annotation;
    public AnnotationInterfaceItem(Annotation annotation) { setAnnotation(annotation); }
    public Annotation getAnnotation() { return annotation; }
    public AnnotationInterfaceItem setAnnotation(Annotation annotation) {
        this.annotation = Objects.requireNonNull(annotation);
        return this;
    }
}
