package com.facebook.ads.redexgen.X;

import android.view.View;

/* renamed from: com.facebook.ads.redexgen.X.Ex, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C0728Ex extends AbstractC1273a9 {
    public View A00;
    public C0704Dz A01;

    public C0728Ex(C0704Dz c0704Dz, C04191r c04191r) {
        super(c0704Dz, c04191r);
        this.A01 = c0704Dz;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1273a9
    public final void A0L() {
        if (this.A00 != null) {
            this.A01.A0E().A3u();
            this.A06.A0E(this.A00);
        } else {
            this.A01.A0E().A3v();
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1273a9
    public final void A0N(InterfaceC03900o interfaceC03900o, C8F c8f, C8D c8d, C04201s c04201s) {
        this.A01.A0E().A3o();
        C1310ak c1310ak = (C1310ak) interfaceC03900o;
        C1276aC c1276aC = new C1276aC(this, c04201s, c1310ak);
        A0E().postDelayed(c1276aC, c8f.A05().A05());
        c1310ak.A0I(this.A01, this.A08, this.A07.A07, new C1275aB(this, c1276aC), c04201s);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1273a9
    public final void A0Q(String str) {
        this.A01.A0E().A3t(str != null);
        super.A0Q(str);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1273a9
    public final void A0T(boolean z) {
        super.A0T(z);
        this.A00 = null;
    }
}
