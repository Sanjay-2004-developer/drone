package com.facebook.ads.redexgen.p284X;

import android.content.res.Configuration;
import android.widget.RelativeLayout;
import java.lang.ref.WeakReference;

/* renamed from: com.facebook.ads.redexgen.X.Ow */
/* loaded from: assets/audience_network.dex */
public abstract class AbstractC4803Ow extends RelativeLayout {
    public boolean A00;
    public final int A01;
    public final AbstractC4905Qa A02;
    public final boolean A03;
    public final boolean A04;
    public final AbstractC5510aS A05;
    public final C5371YA A06;
    public final InterfaceC4419If A07;
    public final C4582LN A08;
    public final InterfaceC4614Lt A09;
    public final InterfaceC4643MM A0A;
    public final C4906Qb A0B;

    public abstract void A0K();

    public abstract void A0L();

    public abstract void A0M();

    public abstract void A0N(boolean z);

    public abstract void A0O(boolean z);

    public abstract boolean A0P();

    public abstract boolean A0Q();

    public abstract C4806Oz getFullScreenAdStyle();

    public AbstractC4803Ow(C5371YA c5371ya, InterfaceC4643MM interfaceC4643MM, InterfaceC4419If interfaceC4419If, AbstractC5510aS abstractC5510aS, int i2, boolean z, boolean z2, InterfaceC4614Lt interfaceC4614Lt) {
        super(c5371ya);
        this.A08 = new C4582LN();
        this.A00 = false;
        C5022ST c5022st = new C5022ST(this);
        this.A02 = c5022st;
        this.A01 = i2;
        this.A06 = c5371ya;
        this.A04 = z;
        this.A03 = z2;
        this.A09 = interfaceC4614Lt;
        this.A0A = interfaceC4643MM;
        this.A05 = abstractC5510aS;
        this.A07 = interfaceC4419If;
        C4906Qb c4906Qb = new C4906Qb(this, 1, new WeakReference(c5022st), c5371ya);
        this.A0B = c4906Qb;
        c4906Qb.A0W(abstractC5510aS.A0C());
        c4906Qb.A0X(abstractC5510aS.A0D());
    }

    public final void A03() {
        if (!this.A00) {
            this.A0B.A0U();
            this.A00 = true;
        }
    }

    public AbstractC5510aS getAdDataBundle() {
        return this.A05;
    }

    public C4906Qb getAdViewabilityChecker() {
        return this.A0B;
    }

    public C4582LN getTouchDataRecorder() {
        return this.A08;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }
}
