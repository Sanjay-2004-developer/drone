package com.facebook.ads.redexgen.p284X;

import android.net.Uri;

/* renamed from: com.facebook.ads.redexgen.X.Vi */
/* loaded from: assets/audience_network.dex */
public final class C5222Vi implements InterfaceC4216FK {
    public InterfaceC4006Bd A02;
    public Object A03;
    public String A04;
    public boolean A05;
    public final InterfaceC4293Gb A06;
    public int A01 = -1;
    public int A00 = 1048576;

    public C5222Vi(InterfaceC4293Gb interfaceC4293Gb) {
        this.A06 = interfaceC4293Gb;
    }

    public final C5222Vi A00(String str) {
        C4336HI.A04(!this.A05);
        this.A04 = str;
        return this;
    }

    public final C3997BS A01(Uri uri) {
        this.A05 = true;
        if (this.A02 == null) {
            this.A02 = new C5302X3();
        }
        return new C3997BS(uri, this.A06, this.A02, this.A01, this.A04, this.A00, this.A03);
    }
}
