package com.facebook.ads.redexgen.X;

/* renamed from: com.facebook.ads.redexgen.X.Bo, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public abstract class AbstractC0657Bo {
    public final InterfaceC0656Bm A00;

    public abstract void A0B(C0788Hh c0788Hh, long j2) throws C05989d;

    public abstract boolean A0C(C0788Hh c0788Hh) throws C05989d;

    public AbstractC0657Bo(InterfaceC0656Bm interfaceC0656Bm) {
        this.A00 = interfaceC0656Bm;
    }

    public final void A00(C0788Hh c0788Hh, long j2) throws C05989d {
        if (A0C(c0788Hh)) {
            A0B(c0788Hh, j2);
        }
    }
}
