package com.facebook.ads.redexgen.X;

import android.content.res.Configuration;
import android.widget.RelativeLayout;
import java.lang.ref.WeakReference;

/* renamed from: com.facebook.ads.redexgen.X.Ow, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public abstract class AbstractC0980Ow extends RelativeLayout {
    public boolean A00;
    public final int A01;
    public final AbstractC1010Qa A02;
    public final boolean A03;
    public final boolean A04;
    public final AbstractC1292aS A05;
    public final YA A06;
    public final InterfaceC0812If A07;
    public final LN A08;
    public final InterfaceC0899Lt A09;
    public final MM A0A;
    public final C1011Qb A0B;

    public abstract void A0K();

    public abstract void A0L();

    public abstract void A0M();

    public abstract void A0N(boolean z);

    public abstract void A0O(boolean z);

    public abstract boolean A0P();

    public abstract boolean A0Q();

    public abstract C0983Oz getFullScreenAdStyle();

    public AbstractC0980Ow(YA ya, MM mm, InterfaceC0812If interfaceC0812If, AbstractC1292aS abstractC1292aS, int i2, boolean z, boolean z2, InterfaceC0899Lt interfaceC0899Lt) {
        super(ya);
        this.A08 = new LN();
        this.A00 = false;
        ST st = new ST(this);
        this.A02 = st;
        this.A01 = i2;
        this.A06 = ya;
        this.A04 = z;
        this.A03 = z2;
        this.A09 = interfaceC0899Lt;
        this.A0A = mm;
        this.A05 = abstractC1292aS;
        this.A07 = interfaceC0812If;
        C1011Qb c1011Qb = new C1011Qb(this, 1, new WeakReference(st), ya);
        this.A0B = c1011Qb;
        c1011Qb.A0W(abstractC1292aS.A0C());
        c1011Qb.A0X(abstractC1292aS.A0D());
    }

    public final void A03() {
        if (!this.A00) {
            this.A0B.A0U();
            this.A00 = true;
        }
    }

    public AbstractC1292aS getAdDataBundle() {
        return this.A05;
    }

    public C1011Qb getAdViewabilityChecker() {
        return this.A0B;
    }

    public LN getTouchDataRecorder() {
        return this.A08;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }
}
