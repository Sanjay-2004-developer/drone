package com.facebook.ads.redexgen.p284X;

import android.os.Handler;
import android.view.Surface;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;

/* renamed from: com.facebook.ads.redexgen.X.IK */
/* loaded from: assets/audience_network.dex */
public final class C4398IK {
    public final Handler A00;
    public final InterfaceC4399IL A01;

    public C4398IK(Handler handler, InterfaceC4399IL interfaceC4399IL) {
        this.A00 = interfaceC4399IL != null ? (Handler) C4336HI.A01(handler) : null;
        this.A01 = interfaceC4399IL;
    }

    public final void A01(int i2, int i3, int i4, float f2) {
        if (this.A01 != null) {
            this.A00.post(new RunnableC4395IH(this, i2, i3, i4, f2));
        }
    }

    public final void A02(int i2, long j2) {
        if (this.A01 != null) {
            this.A00.post(new RunnableC4394IG(this, i2, j2));
        }
    }

    public final void A03(Surface surface) {
        if (this.A01 != null) {
            this.A00.post(new RunnableC4396II(this, surface));
        }
    }

    public final void A04(Format format) {
        if (this.A01 != null) {
            this.A00.post(new RunnableC4393IF(this, format));
        }
    }

    public final void A05(C3965Au c3965Au) {
        if (this.A01 != null) {
            this.A00.post(new RunnableC4397IJ(this, c3965Au));
        }
    }

    public final void A06(C3965Au c3965Au) {
        if (this.A01 != null) {
            this.A00.post(new RunnableC4391ID(this, c3965Au));
        }
    }

    public final void A07(String str, long j2, long j3) {
        if (this.A01 != null) {
            this.A00.post(new RunnableC4392IE(this, str, j2, j3));
        }
    }
}
