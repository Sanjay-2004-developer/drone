package com.facebook.ads.redexgen.X;

import androidx.work.WorkRequest;

/* renamed from: com.facebook.ads.redexgen.X.Wb, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C1163Wb implements InterfaceC0653Bj {
    public final /* synthetic */ C1162Wa A00;

    public C1163Wb(C1162Wa c1162Wa) {
        this.A00 = c1162Wa;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0653Bj
    public final long A6k() {
        CW cw;
        long j2;
        cw = this.A00.A0B;
        j2 = this.A00.A07;
        return cw.A03(j2);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0653Bj
    public final C0652Bi A7l(long granule) {
        CW cw;
        long j2;
        long A00;
        long j3;
        if (granule == 0) {
            j3 = this.A00.A09;
            return new C0652Bi(new C0654Bk(0L, j3));
        }
        cw = this.A00.A0B;
        long A04 = cw.A04(granule);
        C1162Wa c1162Wa = this.A00;
        j2 = c1162Wa.A09;
        A00 = c1162Wa.A00(j2, A04, WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS);
        return new C0652Bi(new C0654Bk(granule, A00));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0653Bj
    public final boolean A95() {
        return true;
    }
}
