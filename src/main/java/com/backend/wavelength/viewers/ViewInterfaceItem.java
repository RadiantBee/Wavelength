package com.backend.wavelength.viewers;

import com.backend.wavelength.models.View;
import java.util.Objects;

public class ViewInterfaceItem extends InterfaceItem {
    private View view;
    public ViewInterfaceItem(View view) { setView(view); }
    public View getView() { return view; }
    public ViewInterfaceItem setView(View view) {
        this.view = Objects.requireNonNull(view);
        return this;
    }
}
