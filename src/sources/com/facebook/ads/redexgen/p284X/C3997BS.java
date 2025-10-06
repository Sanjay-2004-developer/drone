package com.facebook.ads.redexgen.p284X;

import android.net.Uri;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import java.io.IOException;

/* renamed from: com.facebook.ads.redexgen.X.BS */
/* loaded from: assets/audience_network.dex */
public final class C3997BS extends AbstractC5227Vn implements InterfaceC4165ET {
    public long A00;
    public boolean A01;
    public final int A02;
    public final int A03;
    public final Uri A04;
    public final InterfaceC4006Bd A05;
    public final InterfaceC4293Gb A06;
    public final Object A07;
    public final String A08;

    public C3997BS(Uri uri, InterfaceC4293Gb interfaceC4293Gb, InterfaceC4006Bd interfaceC4006Bd, int i2, String str, int i3, Object obj) {
        this.A04 = uri;
        this.A06 = interfaceC4293Gb;
        this.A05 = interfaceC4006Bd;
        this.A03 = i2;
        this.A08 = str;
        this.A02 = i3;
        this.A00 = C7963C.TIME_UNSET;
        this.A07 = obj;
    }

    private void A00(long j2, boolean z) {
        this.A00 = j2;
        this.A01 = z;
        A01(new C5218Ve(this.A00, this.A01, false, this.A07), null);
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC5227Vn
    public final void A02() {
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC5227Vn
    public final void A03(InterfaceC5328XT interfaceC5328XT, boolean z) {
        A00(this.A00, false);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4170EY
    public final InterfaceC5220Vg A4g(C4168EW c4168ew, InterfaceC4286GU interfaceC4286GU) {
        C4336HI.A03(c4168ew.A02 == 0);
        return new C3998BT(this.A04, this.A06.A4U(), this.A05.A4Y(), this.A03, A00(c4168ew), this, interfaceC4286GU, this.A08, this.A02);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4170EY
    public final void AA4() throws IOException {
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4165ET
    public final void ACy(long j2, boolean z) {
        if (j2 == C7963C.TIME_UNSET) {
            j2 = this.A00;
        }
        if (this.A00 == j2 && this.A01 == z) {
            return;
        }
        A00(j2, z);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4170EY
    public final void AET(InterfaceC5220Vg interfaceC5220Vg) {
        ((C3998BT) interfaceC5220Vg).A0R();
    }
}
