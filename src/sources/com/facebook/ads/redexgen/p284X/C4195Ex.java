package com.facebook.ads.redexgen.p284X;

import android.view.View;

/* renamed from: com.facebook.ads.redexgen.X.Ex */
/* loaded from: assets/audience_network.dex */
public final class C4195Ex extends AbstractC5491a9 {
    public View A00;
    public C4135Dz A01;

    public C4195Ex(C4135Dz c4135Dz, C34231r c34231r) {
        super(c4135Dz, c34231r);
        this.A01 = c4135Dz;
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC5491a9
    public final void A0L() {
        if (this.A00 != null) {
            this.A01.A0E().A3u();
            this.A06.A0E(this.A00);
        } else {
            this.A01.A0E().A3v();
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC5491a9
    public final void A0N(InterfaceC33580o interfaceC33580o, C38028F c38028f, C38008D c38008d, C34241s c34241s) {
        this.A01.A0E().A3o();
        C5528ak c5528ak = (C5528ak) interfaceC33580o;
        C5494aC c5494aC = new C5494aC(this, c34241s, c5528ak);
        A0E().postDelayed(c5494aC, c38028f.A05().A05());
        c5528ak.A0I(this.A01, this.A08, this.A07.A07, new C5493aB(this, c5494aC), c34241s);
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC5491a9
    public final void A0Q(String str) {
        this.A01.A0E().A3t(str != null);
        super.A0Q(str);
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC5491a9
    public final void A0T(boolean z) {
        super.A0T(z);
        this.A00 = null;
    }
}
