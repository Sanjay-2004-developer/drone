package com.facebook.ads.redexgen.X;

import android.os.Handler;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;

/* loaded from: assets/audience_network.dex */
public final class AQ {
    public final Handler A00;
    public final AR A01;

    public AQ(Handler handler, AR ar) {
        this.A00 = ar != null ? (Handler) HI.A01(handler) : null;
        this.A01 = ar;
    }

    public final void A01(int i2) {
        if (this.A01 != null) {
            this.A00.post(new AP(this, i2));
        }
    }

    public final void A02(int i2, long j2, long j3) {
        if (this.A01 != null) {
            this.A00.post(new AN(this, i2, j2, j3));
        }
    }

    public final void A03(Format format) {
        if (this.A01 != null) {
            this.A00.post(new AM(this, format));
        }
    }

    public final void A04(C0640Au c0640Au) {
        if (this.A01 != null) {
            this.A00.post(new AO(this, c0640Au));
        }
    }

    public final void A05(C0640Au c0640Au) {
        if (this.A01 != null) {
            this.A00.post(new AK(this, c0640Au));
        }
    }

    public final void A06(String str, long j2, long j3) {
        if (this.A01 != null) {
            this.A00.post(new AL(this, str, j2, j3));
        }
    }
}
