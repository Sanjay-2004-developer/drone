package com.facebook.ads.redexgen.X;

import android.net.Uri;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.IOException;

/* loaded from: assets/audience_network.dex */
public final class BS extends AbstractC1152Vn implements ET {
    public long A00;
    public boolean A01;
    public final int A02;
    public final int A03;
    public final Uri A04;
    public final InterfaceC0649Bd A05;
    public final InterfaceC0758Gb A06;
    public final Object A07;
    public final String A08;

    public BS(Uri uri, InterfaceC0758Gb interfaceC0758Gb, InterfaceC0649Bd interfaceC0649Bd, int i2, String str, int i3, Object obj) {
        this.A04 = uri;
        this.A06 = interfaceC0758Gb;
        this.A05 = interfaceC0649Bd;
        this.A03 = i2;
        this.A08 = str;
        this.A02 = i3;
        this.A00 = C.TIME_UNSET;
        this.A07 = obj;
    }

    private void A00(long j2, boolean z) {
        this.A00 = j2;
        this.A01 = z;
        A01(new C1143Ve(this.A00, this.A01, false, this.A07), null);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1152Vn
    public final void A02() {
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1152Vn
    public final void A03(XT xt, boolean z) {
        A00(this.A00, false);
    }

    @Override // com.facebook.ads.redexgen.X.EY
    public final InterfaceC1145Vg A4g(EW ew, GU gu) {
        HI.A03(ew.A02 == 0);
        return new BT(this.A04, this.A06.A4U(), this.A05.A4Y(), this.A03, A00(ew), this, gu, this.A08, this.A02);
    }

    @Override // com.facebook.ads.redexgen.X.EY
    public final void AA4() throws IOException {
    }

    @Override // com.facebook.ads.redexgen.X.ET
    public final void ACy(long j2, boolean z) {
        if (j2 == C.TIME_UNSET) {
            j2 = this.A00;
        }
        if (this.A00 == j2 && this.A01 == z) {
            return;
        }
        A00(j2, z);
    }

    @Override // com.facebook.ads.redexgen.X.EY
    public final void AET(InterfaceC1145Vg interfaceC1145Vg) {
        ((BT) interfaceC1145Vg).A0R();
    }
}
