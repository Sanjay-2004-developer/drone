package com.facebook.ads.redexgen.p284X;

import android.text.TextUtils;
import android.widget.FrameLayout;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.7K */
/* loaded from: assets/audience_network.dex */
public final class C37467K extends AbstractC5010SH {
    public static byte[] A0L;
    public static String[] A0M = {"Mriq29lS8vjEPztqvg4mnlhqPa1pf4jw", "J0ebGdEZD5oKohgNzUxMA3JiHaSF4bRJ", "IT9tvlYp44pYwsfxgtsksFS", "El43mrOkb3qqMjbYlNbneDDC3riKbt8u", "SsyQgLhJr8BA6K4Jeu0226NIXlotTSUK", "5pKSfcHcmxRzGJ6MCKbxSHPk9j0pnkgf", "vZ9Xs81YGHnjRjGsoTeSsIOHxP", "Y9Sammkz"};
    public AbstractC4740Nv A00;
    public C4837PU A01;
    public EnumC4852Pj A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public final InterfaceC36325H A09;
    public final C4843Pa A0A;
    public final C4964RX A0B;
    public final C373676 A0C;
    public final AbstractC4782Ob A0D;
    public final AbstractC4732Nn A0E;
    public final AbstractC4651MU A0F;
    public final AbstractC4639MI A0G;
    public final AbstractC4631MA A0H;
    public final AbstractC4630M9 A0I;
    public final C4491Jr A0J;
    public final C4475Jb A0K;

    public static String A03(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A0L, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] - i4) - 88);
        }
        return new String(copyOfRange);
    }

    public static void A08() {
        A0L = new byte[]{-3, 21, 7, 5, 21, -1};
    }

    static {
        A08();
    }

    public C37467K(C5371YA c5371ya, InterfaceC4643MM interfaceC4643MM, InterfaceC4419If interfaceC4419If, AbstractC5510aS abstractC5510aS, C37026Q c37026q, InterfaceC4614Lt interfaceC4614Lt) {
        super(c5371ya, interfaceC4643MM, interfaceC4419If, abstractC5510aS, c37026q, interfaceC4614Lt);
        this.A09 = new C4999S6(this);
        AbstractC4631MA abstractC4631MA = new AbstractC4631MA() { // from class: com.facebook.ads.redexgen.X.8A
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.p284X.AbstractC38228a
            /* renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final void A03(C4634MD c4634md) {
                C37467K.this.A07 = true;
            }
        };
        this.A0H = abstractC4631MA;
        AbstractC4639MI abstractC4639MI = new AbstractC4639MI() { // from class: com.facebook.ads.redexgen.X.89
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.p284X.AbstractC38228a
            /* renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final void A03(C4640MJ c4640mj) {
                C37467K.this.A08 = true;
                C37467K.this.A0P();
            }
        };
        this.A0G = abstractC4639MI;
        AbstractC4651MU abstractC4651MU = new AbstractC4651MU() { // from class: com.facebook.ads.redexgen.X.88
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.p284X.AbstractC38228a
            /* renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final void A03(C373372 c373372) {
            }
        };
        this.A0F = abstractC4651MU;
        AbstractC4630M9 abstractC4630M9 = new AbstractC4630M9() { // from class: com.facebook.ads.redexgen.X.80
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.p284X.AbstractC38228a
            /* renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final void A03(C373271 c373271) {
                AbstractC4740Nv abstractC4740Nv;
                C37467K.this.A0F(c373271);
                C37467K.this.A0E(c373271);
                abstractC4740Nv = C37467K.this.A00;
                abstractC4740Nv.A0C(c373271);
            }
        };
        this.A0I = abstractC4630M9;
        AbstractC4782Ob abstractC4782Ob = new AbstractC4782Ob() { // from class: com.facebook.ads.redexgen.X.7t
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.p284X.AbstractC38228a
            /* renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final void A03(C373575 c373575) {
                C4964RX c4964rx;
                C37467K c37467k = C37467K.this;
                c4964rx = c37467k.A0B;
                c37467k.A0D(c373575, c4964rx.getState() != EnumC4903QY.A06, false);
            }
        };
        this.A0D = abstractC4782Ob;
        C37497N c37497n = new C37497N(this);
        this.A0E = c37497n;
        boolean z = false;
        this.A07 = false;
        this.A08 = false;
        this.A06 = false;
        this.A05 = false;
        this.A04 = false;
        C4964RX c4964rx = new C4964RX(super.A03);
        this.A0B = c4964rx;
        c4964rx.setFunnelLoggingHandler(super.A05);
        c4964rx.getEventBus().A03(abstractC4631MA, abstractC4639MI, abstractC4651MU, abstractC4630M9, abstractC4782Ob, c37497n);
        this.A0C = new C373676(super.A03, super.A04, c4964rx, super.A01.A11());
        if (C4403IP.A1Y(super.A03)) {
            this.A0A = new C4843Pa(super.A03, super.A04, c4964rx, super.A01.A11(), null);
        } else {
            this.A0A = null;
        }
        this.A01 = new C4837PU(super.A03, super.A09, super.A01.A0S(), interfaceC4614Lt);
        this.A0J = new C4491Jr(super.A03, super.A05);
        this.A0K = new C4475Jb(super.A03);
        A07();
        c4964rx.setVideoURI(super.A02.A0S(super.A01.A0v().A0D().A08()));
        A05();
        int A03 = super.A01.A0v().A0D().A03();
        if (C4403IP.A1s(super.A03)) {
            this.A05 = A03 == 0;
        } else {
            this.A05 = A03 <= 0;
        }
        if (super.A01.A0v().A0M() && super.A01.A0v().A0D().A02() > 0) {
            z = true;
        }
        this.A03 = z;
        C4590LV.A0M(this, super.A01.A0u().A01().A07(true));
        if (C4403IP.A1m(super.A03)) {
            super.A07.setProgressSpinnerInvisible(true);
        }
    }

    private AbstractC4740Nv A00(int i2) {
        return C4741Nw.A00(new C4743Ny(super.A03, super.A04, super.A08, super.A01, this.A0B, super.A0A, super.A06).A0E(super.A07.getToolbarHeight()).A0H(super.A07).A0D(i2).A0F(this.A0J).A0I(this.A0K).A0K(), null, true);
    }

    private void A04() {
        this.A0B.postDelayed(new C4998S5(this), C4403IP.A0K(super.A03));
    }

    private void A05() {
        this.A0B.postDelayed(new C4997S4(this), C4403IP.A0L(super.A03));
    }

    private void A06() {
        this.A05 = true;
        super.A07.A04();
        AbstractC4740Nv abstractC4740Nv = this.A00;
        if (abstractC4740Nv != null) {
            abstractC4740Nv.A0x();
        }
    }

    private void A07() {
        this.A0B.A0c(this.A0K);
        this.A0B.A0c(this.A0J);
        if (!TextUtils.isEmpty(super.A01.A0v().A0D().A07())) {
            C37176j c37176j = new C37176j(super.A03);
            this.A0B.A0c(c37176j);
            c37176j.setImage(super.A01.A0v().A0D().A07());
        }
        C36906E c36906e = new C36906E(super.A03, true, super.A05);
        this.A0B.A0c(c36906e);
        this.A0B.A0c(new C4493Ju(c36906e, EnumC4865Pw.A03, true));
        this.A0B.A0c(new C37116Z(super.A03));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0D(C373575 c373575, boolean z, boolean z2) {
        if (this.A06) {
            return;
        }
        if (A0M[6].length() != 26) {
            throw new RuntimeException();
        }
        String[] strArr = A0M;
        strArr[2] = "N5ZIPH8mvSXK1CHoPTlSEsF";
        strArr[7] = "PVGkj9Ta";
        this.A06 = true;
        if (!this.A05) {
            A06();
        }
        AbstractC4740Nv abstractC4740Nv = this.A00;
        if (abstractC4740Nv != null) {
            abstractC4740Nv.A0B(c373575);
        }
        super.A07.setToolbarActionMessage(A03(0, 0, 25));
        A0H(z, z2);
        super.A07.setToolbarActionMode(getCloseButtonStyle());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0E(C373271 c373271) {
        if (this.A0B.getState() == EnumC4903QY.A02 && C4403IP.A1E(super.A03)) {
            this.A0B.postDelayed(new C5000S7(this, c373271), DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0F(C373271 c373271) {
        int A00 = c373271.A00();
        if (this.A03) {
            int currentPosMs = A00 / 1000;
            int A02 = super.A01.A0v().A0D().A02() - currentPosMs;
            if (!ViewOnClickListenerC5058T3.A08(super.A01)) {
                if (A02 > 0) {
                    super.A07.setToolbarActionMessage(super.A01.A10().A02().replace(A03(0, 6, 74), String.valueOf(A02)));
                } else {
                    super.A07.setToolbarActionMessage(A03(0, 0, 25));
                }
            }
            if (A02 <= 0) {
                String[] strArr = A0M;
                String str = strArr[2];
                String str2 = strArr[7];
                int totalSecondsForReward = str.length();
                int currentPosMs2 = str2.length();
                if (totalSecondsForReward == currentPosMs2) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A0M;
                strArr2[0] = "PXM0w4DTcyhv6xVVxlaJPbpxowOdlGPl";
                strArr2[4] = "ZagmJHoPVKqTZKI94Zh80WtjAbW4VeCE";
                A0H(false, false);
            }
        }
        int currentPosMs3 = super.A01.A0v().A0D().A03();
        float f2 = currentPosMs3 * 1000.0f;
        int currentPosMs4 = this.A0B.getDuration();
        float seenPercentage = A00 / Math.min(f2, currentPosMs4);
        super.A07.setProgress(100.0f * seenPercentage);
        if (seenPercentage >= 1.0f && !this.A05) {
            A06();
            AbstractC4613Ls abstractC4613Ls = super.A07;
            int currentPosMs5 = getCloseButtonStyle();
            abstractC4613Ls.setToolbarActionMode(currentPosMs5);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0G(String str) {
        int i2 = 0;
        int i3 = 0;
        C4964RX c4964rx = this.A0B;
        if (c4964rx != null) {
            i2 = c4964rx.getCurrentPositionInMillis();
            i3 = this.A0B.getDuration();
            this.A0B.A0Z(3);
        }
        super.A03.A0E().A2v(str);
        if (C4403IP.A1F(super.A03)) {
            A0D(new C373575(i2, i3), false, true);
            return;
        }
        InterfaceC4614Lt interfaceC4614Lt = super.A08;
        int duration = A0M[3].charAt(0);
        if (duration == 122) {
            throw new RuntimeException();
        }
        A0M[3] = "uhCmlX27t5rzSWT78KYVdoY12DutI5Be";
        interfaceC4614Lt.A3z(super.A09.A6r());
        super.A08.A3z(super.A09.A6n());
    }

    private synchronized void A0H(boolean z, boolean z2) {
        if (this.A03 && !z && !z2) {
            super.A08.A3z(super.A09.A5o());
            this.A01.A05();
            this.A03 = false;
            AbstractC4740Nv abstractC4740Nv = this.A00;
            if (abstractC4740Nv != null) {
                abstractC4740Nv.A0v();
            }
            return;
        }
        this.A03 = false;
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC5010SH
    public final void A0Q() {
        C4590LV.A0L(this.A00);
        C4590LV.A0L(super.A07);
        this.A0B.setVolume(super.A01.A0v().A0D().A09() ? 0.0f : 1.0f);
        this.A0B.A0b(EnumC4852Pj.A02, 20);
        AbstractC4740Nv abstractC4740Nv = this.A00;
        if (abstractC4740Nv != null && this.A03) {
            abstractC4740Nv.A0w();
        }
        AbstractC4740Nv abstractC4740Nv2 = this.A00;
        if (abstractC4740Nv2 != null && !this.A05) {
            abstractC4740Nv2.A0y();
        }
        A04();
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC5010SH
    public final void A0S(C36345J c36345j) {
        c36345j.A0N(this.A09);
        int orientation = c36345j.A0J().getResources().getConfiguration().orientation;
        AbstractC4740Nv A00 = A00(orientation);
        this.A00 = A00;
        addView(A00, AbstractC5010SH.A0E);
        addView(super.A07, new FrameLayout.LayoutParams(-1, super.A07.getToolbarHeight()));
        C4590LV.A0H(this.A00);
        C4590LV.A0H(super.A07);
        AbstractC4740Nv abstractC4740Nv = this.A00;
        setUpFullscreenMode(abstractC4740Nv != null && abstractC4740Nv.A10());
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC5010SH
    public final boolean A0T() {
        AbstractC4740Nv abstractC4740Nv = this.A00;
        return abstractC4740Nv != null && abstractC4740Nv.A11(this.A03);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4615Lu
    public final void ACJ(boolean z) {
        if (this.A0B.A0i()) {
            return;
        }
        this.A02 = this.A0B.getVideoStartReason();
        this.A04 = z;
        this.A0B.A0e(false, 13);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4615Lu
    public final void ACj(boolean z) {
        EnumC4852Pj enumC4852Pj;
        if (this.A0B.A0j() || this.A06 || this.A0B.getState() == EnumC4903QY.A06 || (enumC4852Pj = this.A02) == null) {
            return;
        }
        if (!this.A04 || z) {
            C4964RX c4964rx = this.A0B;
            String[] strArr = A0M;
            if (strArr[0].charAt(8) == strArr[4].charAt(8)) {
                throw new RuntimeException();
            }
            A0M[1] = "5vrQw9TAnlgebYwA7tbvLzoGHglPMjBr";
            c4964rx.A0b(enumC4852Pj, 19);
        }
    }

    private int getCloseButtonStyle() {
        AbstractC4740Nv abstractC4740Nv = this.A00;
        if (abstractC4740Nv != null) {
            return abstractC4740Nv.getCloseButtonStyle();
        }
        return 0;
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC5010SH, com.facebook.ads.redexgen.p284X.InterfaceC4615Lu
    public final void onDestroy() {
        super.onDestroy();
        if (C4403IP.A1X(super.A03)) {
            super.A03.A0A().AFz(this.A0B);
        }
        AbstractC4740Nv abstractC4740Nv = this.A00;
        if (abstractC4740Nv != null) {
            abstractC4740Nv.A0u();
        }
        C4964RX c4964rx = this.A0B;
        if (c4964rx != null) {
            if (!this.A06) {
                c4964rx.A0a(EnumC4847Pe.A05);
            }
            this.A0B.getEventBus().A04(this.A0H, this.A0G, this.A0F, this.A0I, this.A0D, this.A0E);
            this.A0B.A0V();
        }
        C4843Pa c4843Pa = this.A0A;
        if (c4843Pa != null) {
            c4843Pa.A0A();
        }
        this.A0C.A0g();
    }

    public void setServerSideRewardHandler(C4837PU c4837pu) {
        this.A01 = c4837pu;
    }
}
