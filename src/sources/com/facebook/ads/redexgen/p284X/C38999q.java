package com.facebook.ads.redexgen.p284X;

import android.os.Handler;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;

/* renamed from: com.facebook.ads.redexgen.X.9q */
/* loaded from: assets/audience_network.dex */
public final class C38999q {
    public int A00;
    public int A01;
    public Handler A03;
    public Object A04;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public final InterfaceC38979o A0A;
    public final InterfaceC38989p A0B;
    public final AbstractC39089z A0C;
    public long A02 = C7963C.TIME_UNSET;
    public boolean A05 = true;

    public C38999q(InterfaceC38979o interfaceC38979o, InterfaceC38989p interfaceC38989p, AbstractC39089z abstractC39089z, int i2, Handler handler) {
        this.A0A = interfaceC38979o;
        this.A0B = interfaceC38989p;
        this.A0C = abstractC39089z;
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

    public final InterfaceC38989p A04() {
        return this.A0B;
    }

    public final C38999q A05() {
        C4336HI.A04(!this.A09);
        if (this.A02 == C7963C.TIME_UNSET) {
            C4336HI.A03(this.A05);
        }
        this.A09 = true;
        this.A0A.AF4(this);
        return this;
    }

    public final C38999q A06(int i2) {
        C4336HI.A04(!this.A09);
        this.A00 = i2;
        return this;
    }

    public final C38999q A07(Object obj) {
        C4336HI.A04(!this.A09);
        this.A04 = obj;
        return this;
    }

    public final AbstractC39089z A08() {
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
        C4336HI.A04(this.A09);
        C4336HI.A04(this.A03.getLooper().getThread() != Thread.currentThread());
        while (!this.A08) {
            wait();
        }
        return this.A07;
    }

    public final synchronized boolean A0D() {
        return this.A06;
    }
}
