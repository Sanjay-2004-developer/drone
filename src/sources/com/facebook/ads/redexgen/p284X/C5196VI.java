package com.facebook.ads.redexgen.p284X;

import android.os.Handler;
import android.support.v4.media.session.PlaybackStateCompat;

/* renamed from: com.facebook.ads.redexgen.X.VI */
/* loaded from: assets/audience_network.dex */
public final class C5196VI implements InterfaceC4289GX, InterfaceC4316Gy<Object> {
    public int A00;
    public long A01;
    public long A02;
    public long A03;
    public long A04;
    public long A05;
    public final Handler A06;
    public final InterfaceC4288GW A07;
    public final InterfaceC4339HL A08;
    public final C4372Hs A09;

    public C5196VI() {
        this(null, null, 1000000L, 2000, InterfaceC4339HL.A00);
    }

    public C5196VI(Handler handler, InterfaceC4288GW interfaceC4288GW, long j2, int i2, InterfaceC4339HL interfaceC4339HL) {
        this.A06 = handler;
        this.A07 = interfaceC4288GW;
        this.A09 = new C4372Hs(i2);
        this.A08 = interfaceC4339HL;
        this.A01 = j2;
    }

    private void A01(int i2, long j2, long j3) {
        Handler handler = this.A06;
        if (handler != null && this.A07 != null) {
            handler.post(new RunnableC4299Gh(this, i2, j2, j3));
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4289GX
    public final synchronized long A62() {
        return this.A01;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4316Gy
    public final synchronized void AAm(Object obj, int i2) {
        this.A02 += i2;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4316Gy
    public final synchronized void ADE(Object obj) {
        C4336HI.A04(this.A00 > 0);
        long nowMs = this.A08.A5O();
        int i2 = (int) (nowMs - this.A03);
        this.A05 += i2;
        long j2 = this.A04;
        long j3 = this.A02;
        this.A04 = j2 + j3;
        if (i2 > 0) {
            this.A09.A03((int) Math.sqrt(j3), (8000 * j3) / i2);
            if (this.A05 >= 2000 || this.A04 >= PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED) {
                this.A01 = (long) this.A09.A02(0.5f);
            }
        }
        A01(i2, this.A02, this.A01);
        int sampleElapsedTimeMs = this.A00 - 1;
        this.A00 = sampleElapsedTimeMs;
        if (sampleElapsedTimeMs > 0) {
            this.A03 = nowMs;
        }
        this.A02 = 0L;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4316Gy
    public final synchronized void ADF(Object obj, C4298Gg c4298Gg) {
        if (this.A00 == 0) {
            this.A03 = this.A08.A5O();
        }
        this.A00++;
    }
}
