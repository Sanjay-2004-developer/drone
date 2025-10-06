package com.facebook.ads.redexgen.p284X;

import android.app.Activity;

/* renamed from: com.facebook.ads.redexgen.X.KT */
/* loaded from: assets/audience_network.dex */
public final class C4526KT {
    public static final C4526KT A04 = new C4526KT(new C5119U3(), new C5118U2());
    public final InterfaceC4525KS A02;
    public final InterfaceC4580LL A03;
    public boolean A01 = true;
    public long A00 = -1;

    public C4526KT(InterfaceC4580LL interfaceC4580LL, InterfaceC4525KS interfaceC4525KS) {
        this.A03 = interfaceC4580LL;
        this.A02 = interfaceC4525KS;
    }

    public static C4526KT A00() {
        return A04;
    }

    public final synchronized void A01() {
        this.A01 = false;
        this.A00 = this.A03.A4w();
    }

    public final synchronized void A02() {
        this.A00 = -1L;
    }

    public final boolean A03() {
        Activity lastResumedActivity = this.A02.A79();
        boolean z = true;
        if (lastResumedActivity != null) {
            return true;
        }
        synchronized (C4526KT.class) {
            if (this.A01) {
                return true;
            }
            if (this.A00 >= 0 && this.A03.A4w() - this.A00 >= 1000) {
                z = false;
            }
            return z;
        }
    }
}
