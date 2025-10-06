package com.facebook.ads.redexgen.p284X;

import java.util.LinkedList;
import java.util.List;

/* renamed from: com.facebook.ads.redexgen.X.JE */
/* loaded from: assets/audience_network.dex */
public final class C4454JE {
    public final InterfaceC4452JC A0B;
    public final boolean A0F;
    public final String A0C = C4454JE.class.getSimpleName();
    public final int A07 = 101;
    public final int A0A = 102;
    public final int A08 = 103;
    public final int A03 = 104;
    public final int A09 = 105;
    public final int A02 = 106;
    public final int A04 = 107;
    public final int A05 = 108;
    public final int A06 = 109;
    public final int A01 = 110;
    public final boolean A0E = false;
    public long A00 = -1;
    public final List<C4453JD> A0D = new LinkedList();

    public C4454JE(C37537S c37537s, InterfaceC4452JC interfaceC4452JC) {
        int nativeViewabilityHistorySamplingRate = C4405IR.A0D(c37537s);
        if (nativeViewabilityHistorySamplingRate < 1) {
            this.A0F = false;
        } else {
            this.A0F = c37537s.A08().A00() < 1.0d / ((double) nativeViewabilityHistorySamplingRate);
        }
        this.A0B = interfaceC4452JC;
    }

    private int A00() {
        return this.A0B.A6W();
    }

    private int A01() {
        if (this.A00 > 0) {
            return (int) (System.currentTimeMillis() - this.A00);
        }
        return -1;
    }

    private void A03(C4453JD c4453jd) {
        synchronized (this.A0D) {
            this.A0D.add(c4453jd);
        }
    }

    public final void A04() {
        if (!this.A0F) {
            return;
        }
        A03(new C4453JD(A01(), 110, A00(), null));
    }

    public final void A05() {
        if (!this.A0F) {
            return;
        }
        A03(new C4453JD(A01(), 106, A00(), null));
    }

    public final void A06() {
        if (!this.A0F) {
            return;
        }
        A03(new C4453JD(A01(), 104, A00(), null));
    }

    public final void A07() {
        if (!this.A0F) {
            return;
        }
        A03(new C4453JD(A01(), 109, -1, null));
    }

    public final void A08() {
        if (!this.A0F) {
            return;
        }
        A03(new C4453JD(A01(), 108, A00(), null));
    }

    public final void A09() {
        if (!this.A0F) {
            return;
        }
        this.A00 = System.currentTimeMillis();
        A03(new C4453JD(0, 101, -1, null));
    }

    public final void A0A() {
        if (!this.A0F) {
            return;
        }
        A03(new C4453JD(A01(), 105, A00(), null));
    }

    public final void A0B() {
        if (!this.A0F) {
            return;
        }
        A03(new C4453JD(A01(), 102, A00(), null));
    }

    public final void A0C(C37537S c37537s, String str) {
        if (!this.A0F) {
            return;
        }
        A03(new C4453JD(A01(), 103, A00(), null));
        ExecutorC4595La.A06.execute(new RunnableC4451JB(this, str, c37537s));
    }
}
