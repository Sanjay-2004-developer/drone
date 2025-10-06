package com.facebook.ads.redexgen.p284X;

import android.os.Handler;

/* renamed from: com.facebook.ads.redexgen.X.6w */
/* loaded from: assets/audience_network.dex */
public class C37276w extends AbstractC4560L1 {
    public final /* synthetic */ C4501K2 A00;

    public C37276w(C4501K2 c4501k2) {
        this.A00 = c4501k2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.p284X.AbstractC38228a
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final void A03(C4561L2 c4561l2) {
        C4964RX c4964rx;
        boolean z;
        Handler handler;
        boolean A0D;
        boolean z2;
        Handler handler2;
        int i2;
        c4964rx = this.A00.A01;
        if (c4964rx == null) {
            return;
        }
        z = this.A00.A03;
        if (z || c4561l2.A00().getAction() != 0) {
            return;
        }
        handler = this.A00.A05;
        handler.removeCallbacksAndMessages(null);
        A0D = this.A00.A0D(EnumC4874Q5.A05);
        if (A0D) {
            this.A00.A03();
            this.A00.A06(true, false);
        }
        z2 = this.A00.A02;
        if (!z2) {
            return;
        }
        handler2 = this.A00.A05;
        C4502K3 c4502k3 = new C4502K3(this);
        i2 = this.A00.A00;
        handler2.postDelayed(c4502k3, i2);
    }
}
