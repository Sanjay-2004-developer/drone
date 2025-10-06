package com.facebook.ads.redexgen.p284X;

import androidx.work.WorkRequest;

/* renamed from: com.facebook.ads.redexgen.X.Wb */
/* loaded from: assets/audience_network.dex */
public class C5274Wb implements InterfaceC4012Bj {
    public final /* synthetic */ C5273Wa A00;

    public C5274Wb(C5273Wa c5273Wa) {
        this.A00 = c5273Wa;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4012Bj
    public final long A6k() {
        AbstractC4052CW abstractC4052CW;
        long j2;
        abstractC4052CW = this.A00.A0B;
        j2 = this.A00.A07;
        return abstractC4052CW.A03(j2);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4012Bj
    public final C4011Bi A7l(long granule) {
        AbstractC4052CW abstractC4052CW;
        long j2;
        long A00;
        long j3;
        if (granule == 0) {
            j3 = this.A00.A09;
            return new C4011Bi(new C4013Bk(0L, j3));
        }
        abstractC4052CW = this.A00.A0B;
        long A04 = abstractC4052CW.A04(granule);
        C5273Wa c5273Wa = this.A00;
        j2 = c5273Wa.A09;
        A00 = c5273Wa.A00(j2, A04, WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS);
        return new C4011Bi(new C4013Bk(granule, A00));
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4012Bj
    public final boolean A95() {
        return true;
    }
}
