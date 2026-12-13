package com.backend.wavelength.viewers;

import com.backend.wavelength.models.Signals;
import java.util.Objects;

public class SignalsInterfaceItem extends InterfaceItem {
    private Signals signals;
    public SignalsInterfaceItem(Signals signals) { setSignals(signals); }
    public Signals getSignals() { return signals; }
    public SignalsInterfaceItem setSignals(Signals signals) {
        this.signals = Objects.requireNonNull(signals);
        return this;
    }
}
