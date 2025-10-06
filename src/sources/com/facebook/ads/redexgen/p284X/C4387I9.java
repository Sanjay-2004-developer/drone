package com.facebook.ads.redexgen.p284X;

import android.hardware.display.DisplayManager;

/* renamed from: com.facebook.ads.redexgen.X.I9 */
/* loaded from: assets/audience_network.dex */
public final class C4387I9 implements DisplayManager.DisplayListener {
    public final DisplayManager A00;
    public final /* synthetic */ C4389IB A01;

    public C4387I9(C4389IB c4389ib, DisplayManager displayManager) {
        this.A01 = c4389ib;
        this.A00 = displayManager;
    }

    public final void A00() {
        this.A00.registerDisplayListener(this, null);
    }

    public final void A01() {
        this.A00.unregisterDisplayListener(this);
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayAdded(int i2) {
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayChanged(int i2) {
        if (i2 != 0) {
            return;
        }
        this.A01.A03();
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayRemoved(int i2) {
    }
}
