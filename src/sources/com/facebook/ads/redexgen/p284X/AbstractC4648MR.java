package com.facebook.ads.redexgen.p284X;

import android.widget.FrameLayout;

/* renamed from: com.facebook.ads.redexgen.X.MR */
/* loaded from: assets/audience_network.dex */
public abstract class AbstractC4648MR extends FrameLayout {
    public int A00;
    public EnumC34502I A01;
    public C34512J A02;
    public C34522K A03;
    public final C34482G A04;
    public final C5371YA A05;
    public final InterfaceC4419If A06;
    public final InterfaceC4614Lt A07;
    public final InterfaceC4615Lu A08;
    public final String A09;
    public final C34031X A0A;
    public final InterfaceC4650MT A0B;

    public abstract void A0L();

    public abstract void A0M();

    public abstract void A0N(C34522K c34522k, EnumC34502I enumC34502I);

    public abstract void A0O(C34522K c34522k, EnumC34502I enumC34502I);

    public abstract boolean A0P();

    public AbstractC4648MR(C5371YA c5371ya, InterfaceC4419If interfaceC4419If, String str) {
        this(c5371ya, interfaceC4419If, str, null, null, null);
    }

    public AbstractC4648MR(C5371YA c5371ya, InterfaceC4419If interfaceC4419If, String str, C34031X c34031x, InterfaceC4615Lu interfaceC4615Lu, InterfaceC4614Lt interfaceC4614Lt) {
        super(c5371ya);
        this.A00 = 0;
        this.A01 = EnumC34502I.A04;
        this.A03 = null;
        this.A0B = new C5080TP(this);
        this.A05 = c5371ya;
        this.A06 = interfaceC4419If;
        this.A08 = interfaceC4615Lu;
        this.A07 = interfaceC4614Lt;
        this.A09 = str;
        this.A0A = c34031x;
        this.A04 = C34492H.A00(c5371ya.A01());
    }

    public static /* synthetic */ int A00(AbstractC4648MR abstractC4648MR) {
        int i2 = abstractC4648MR.A00;
        abstractC4648MR.A00 = i2 + 1;
        return i2;
    }

    public static /* synthetic */ int A01(AbstractC4648MR abstractC4648MR) {
        int i2 = abstractC4648MR.A00;
        abstractC4648MR.A00 = i2 - 1;
        return i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0B() {
        if (this.A02.A0A()) {
            this.A06.A9F(this.A09, this.A02.A02());
            this.A02.A03();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0C() {
        this.A03 = null;
        this.A02.A05();
        A0L();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0D(C34522K c34522k) {
        this.A02.A08(this.A01);
        A0N(c34522k, this.A01);
        C33650v.A01(this.A05).A0L();
        if (A0P()) {
            A0B();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0E(C34522K c34522k) {
        this.A03 = c34522k;
        this.A02.A09(this.A01, this.A00);
        A0O(c34522k, this.A01);
    }

    public final void A0J() {
        A0B();
    }

    public final void A0K() {
        this.A02 = new C34512J(new C4427In(this.A09, this.A06));
        InterfaceC4615Lu interfaceC4615Lu = this.A08;
        if (interfaceC4615Lu != null) {
            interfaceC4615Lu.ACJ(true);
        }
        A0C();
    }
}
