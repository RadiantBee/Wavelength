package com.backend.wavelenght.viewers;

import com.backend.wavelenght.models.View;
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
