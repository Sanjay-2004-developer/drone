package com.facebook.ads.redexgen.p284X;

import android.os.Handler;

/* renamed from: com.facebook.ads.redexgen.X.6y */
/* loaded from: assets/audience_network.dex */
public class C37296y extends AbstractC4639MI {
    public final /* synthetic */ C4501K2 A00;

    public C37296y(C4501K2 c4501k2) {
        this.A00 = c4501k2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.p284X.AbstractC38228a
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final void A03(C4640MJ c4640mj) {
        boolean z;
        boolean z2;
        boolean A0D;
        Handler handler;
        int i2;
        boolean z3;
        boolean A0D2;
        z = this.A00.A03;
        if (!z) {
            return;
        }
        z2 = this.A00.A02;
        if (!z2) {
            return;
        }
        this.A00.A03 = false;
        A0D = this.A00.A0D(EnumC4874Q5.A04);
        if (!A0D) {
            z3 = this.A00.A04;
            if (!z3) {
                A0D2 = this.A00.A0D(EnumC4874Q5.A03);
                if (!A0D2) {
                    return;
                }
                this.A00.A03();
                this.A00.A06(true, true);
                return;
            }
        }
        this.A00.A04 = false;
        handler = this.A00.A05;
        C4503K4 c4503k4 = new C4503K4(this);
        i2 = this.A00.A00;
        handler.postDelayed(c4503k4, i2);
    }
}
