package com.facebook.ads.redexgen.p284X;

import android.os.Handler;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;

/* renamed from: com.facebook.ads.redexgen.X.AQ */
/* loaded from: assets/audience_network.dex */
public final class C3935AQ {
    public final Handler A00;
    public final InterfaceC3936AR A01;

    public C3935AQ(Handler handler, InterfaceC3936AR interfaceC3936AR) {
        this.A00 = interfaceC3936AR != null ? (Handler) C4336HI.A01(handler) : null;
        this.A01 = interfaceC3936AR;
    }

    public final void A01(int i2) {
        if (this.A01 != null) {
            this.A00.post(new RunnableC3934AP(this, i2));
        }
    }

    public final void A02(int i2, long j2, long j3) {
        if (this.A01 != null) {
            this.A00.post(new RunnableC3932AN(this, i2, j2, j3));
        }
    }

    public final void A03(Format format) {
        if (this.A01 != null) {
            this.A00.post(new RunnableC3931AM(this, format));
        }
    }

    public final void A04(C3965Au c3965Au) {
        if (this.A01 != null) {
            this.A00.post(new RunnableC3933AO(this, c3965Au));
        }
    }

    public final void A05(C3965Au c3965Au) {
        if (this.A01 != null) {
            this.A00.post(new RunnableC3929AK(this, c3965Au));
        }
    }

    public final void A06(String str, long j2, long j3) {
        if (this.A01 != null) {
            this.A00.post(new RunnableC3930AL(this, str, j2, j3));
        }
    }
}
