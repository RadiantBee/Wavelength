package com.backend.wavelength.viewers;

import java.util.Objects;

public class WebInterfaceView extends InterfaceView {
    private String path = "";

    public WebInterfaceView setPath(String path) {
        this.path = Objects.requireNonNull(path);
        return this;
    }

    public String getPath() { return path; }
}
