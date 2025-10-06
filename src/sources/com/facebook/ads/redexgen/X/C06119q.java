package com.facebook.ads.redexgen.X;

import android.os.Handler;
import com.mbridge.msdk.playercommon.exoplayer2.C;

/* renamed from: com.facebook.ads.redexgen.X.9q, reason: invalid class name and case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C06119q {
    public int A00;
    public int A01;
    public Handler A03;
    public Object A04;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public final InterfaceC06099o A0A;
    public final InterfaceC06109p A0B;
    public final AbstractC06199z A0C;
    public long A02 = C.TIME_UNSET;
    public boolean A05 = true;

    public C06119q(InterfaceC06099o interfaceC06099o, InterfaceC06109p interfaceC06109p, AbstractC06199z abstractC06199z, int i2, Handler handler) {
        this.A0A = interfaceC06099o;
        this.A0B = interfaceC06109p;
        this.A0C = abstractC06199z;
        this.A03 = handler;
        this.A01 = i2;
    }

    public final int A00() {
        return this.A00;
    }

    public final int A01() {
        return this.A01;
    }

    public final long A02() {
        return this.A02;
    }

    public final Handler A03() {
        return this.A03;
    }

    public final InterfaceC06109p A04() {
        return this.A0B;
    }

    public final C06119q A05() {
        HI.A04(!this.A09);
        if (this.A02 == C.TIME_UNSET) {
            HI.A03(this.A05);
        }
        this.A09 = true;
        this.A0A.AF4(this);
        return this;
    }

    public final C06119q A06(int i2) {
        HI.A04(!this.A09);
        this.A00 = i2;
        return this;
    }

    public final C06119q A07(Object obj) {
        HI.A04(!this.A09);
        this.A04 = obj;
        return this;
    }

    public final AbstractC06199z A08() {
        return this.A0C;
    }

    public final Object A09() {
        return this.A04;
    }

    public final synchronized void A0A(boolean z) {
        this.A07 |= z;
        this.A08 = true;
        notifyAll();
    }

    public final boolean A0B() {
        return this.A05;
    }

    public final synchronized boolean A0C() throws InterruptedException {
        HI.A04(this.A09);
        HI.A04(this.A03.getLooper().getThread() != Thread.currentThread());
        while (!this.A08) {
            wait();
        }
        return this.A07;
    }

    public final synchronized boolean A0D() {
        return this.A06;
    }
}
