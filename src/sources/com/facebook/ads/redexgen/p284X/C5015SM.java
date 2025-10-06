package com.facebook.ads.redexgen.p284X;

import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import java.util.Arrays;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: com.facebook.ads.redexgen.X.SM */
/* loaded from: assets/audience_network.dex */
public final class C5015SM extends AbstractC4803Ow {
    public static byte[] A0W;
    public static String[] A0X = {"zF", "YuhgBsbCJ4GENG72FYuTSQ3UxVCmrs0t", "RSfzcHToFNO8jc1tX2m0S0AZ0vbf9kKl", "p", "lGjhRdALEILVIUsiuWCm6MXJK2R8L6Co", "wXQvDYR5huLQKlTsBS5mG0rN7ygrQvR2", "AYgBJnzxyMi9rrwHO3oB8yOhTSWVLxNu", "3k2Jytm7iEKA6X2jmmGhgFSNDYaf4AHR"};
    public static final int A0Y;
    public static final int A0Z;
    public static final int A0a;
    public static final int A0b;
    public static final int A0c;
    public static final int A0d;
    public static final int A0e;
    public static final int A0f;
    public static final int A0g;
    public static final int A0h;
    public C33921M A00;
    public C4546Kn A01;
    public EnumC4852Pj A02;
    public C4471JX A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public final int A08;
    public final int A09;
    public final int A0A;
    public final int A0B;
    public final C5371YA A0C;
    public final AbstractC4710NR A0D;
    public final ViewOnClickListenerC5058T3 A0E;
    public final InterfaceC4807P0 A0F;
    public final C4835PS A0G;
    public final C4843Pa A0H;
    public final C4964RX A0I;
    public final C373676 A0J;
    public final AbstractC4782Ob A0K;
    public final AbstractC4732Nn A0L;
    public final AbstractC4651MU A0M;
    public final AbstractC4639MI A0N;
    public final AbstractC4631MA A0O;
    public final AbstractC4630M9 A0P;
    public final C4501K2 A0Q;
    public final C4491Jr A0R;
    public final C4475Jb A0S;
    public final C4467JT A0T;
    public final boolean A0U;
    public final boolean A0V;

    public static String A08(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A0W, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] - i4) - 44);
        }
        return new String(copyOfRange);
    }

    public static void A0D() {
        A0W = new byte[]{-55, -43, -45, -108, -52, -57, -55, -53, -56, -43, -43, -47, -108, -57, -54, -39, -108, -49, -44, -38, -53, -40, -39, -38, -49, -38, -49, -57, -46, -108, -55, -46, -49, -55, -47, -53, -54, 27, 14, 32, 10, 27, 13, 14, 13, 8, 31, 18, 13, 14, 24};
    }

    static {
        A0D();
        A0b = (int) (C4553Ku.A02 * 48.0f);
        int A01 = C34712d.A01(-1, 77);
        A0Z = A01;
        A0g = (int) (C4553Ku.A02 * 26.0f);
        A0h = (int) (C4553Ku.A02 * 12.0f);
        A0d = (int) (C4553Ku.A02 * 12.0f);
        A0e = (int) (C4553Ku.A02 * 44.0f);
        A0c = (int) (C4553Ku.A02 * 8.0f);
        A0f = (int) (C4553Ku.A02 * 16.0f);
        A0a = C34712d.A01(A01, 90);
        A0Y = (int) (C4553Ku.A02 * 4.0f);
    }

    public C5015SM(C5371YA c5371ya, InterfaceC4419If interfaceC4419If, AbstractC5510aS abstractC5510aS, C37026Q c37026q, InterfaceC4643MM interfaceC4643MM, int i2, InterfaceC4614Lt interfaceC4614Lt, C4427In c4427In, int i3, int i4, int i5, boolean z, int i6, boolean z2, boolean z3, boolean z4, InterfaceC4807P0 interfaceC4807P0) {
        super(c5371ya, interfaceC4643MM, interfaceC4419If, abstractC5510aS, i2, z3, z4, interfaceC4614Lt);
        C33921M A00;
        this.A04 = false;
        this.A05 = false;
        this.A07 = false;
        AbstractC4631MA abstractC4631MA = new AbstractC4631MA() { // from class: com.facebook.ads.redexgen.X.8x
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.p284X.AbstractC38228a
            /* renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final void A03(C4634MD c4634md) {
                C5015SM.this.A07 = true;
            }
        };
        this.A0O = abstractC4631MA;
        AbstractC4639MI abstractC4639MI = new AbstractC4639MI() { // from class: com.facebook.ads.redexgen.X.8q
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.p284X.AbstractC38228a
            /* renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final void A03(C4640MJ c4640mj) {
                if (!((AbstractC4803Ow) C5015SM.this).A08.A07()) {
                    C5015SM.this.A03();
                }
            }
        };
        this.A0N = abstractC4639MI;
        AbstractC4651MU abstractC4651MU = new AbstractC4651MU() { // from class: com.facebook.ads.redexgen.X.8l
            @Override // com.facebook.ads.redexgen.p284X.AbstractC38228a
            public final /* bridge */ /* synthetic */ void A03(C373372 c373372) {
            }
        };
        this.A0M = abstractC4651MU;
        AbstractC4630M9 abstractC4630M9 = new AbstractC4630M9() { // from class: com.facebook.ads.redexgen.X.8X
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.p284X.AbstractC38228a
            /* renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final void A03(C373271 c373271) {
                InterfaceC4807P0 interfaceC4807P02;
                C5015SM.this.A0G(c373271);
                float A002 = c373271.A00();
                interfaceC4807P02 = C5015SM.this.A0F;
                interfaceC4807P02.ABO(A002);
            }
        };
        this.A0P = abstractC4630M9;
        AbstractC4782Ob abstractC4782Ob = new AbstractC4782Ob() { // from class: com.facebook.ads.redexgen.X.8E
            public static String[] A01 = {"WHlfg22LQewOceL2LP0nfjs", "MLczN6H9d0ts9YHCrKUbmxW9Pv4xX40Z", "bfgAoKxvo7gEuP52Z2EO408IJ8JPPLb2", "8W4TrLCVwT5pN341HhH6D3mP2byMMwpU", "ScQcjv0hvXE5sqpvLhFnJdo", "ew857MaMURY893GG0hi3zO6RFtTWvxkk", "kzrdBoT0QozH1fOZ2V6a3FXV0JrhAD1i", "6tn8KSSYbJPeTKsUVc3lRKjtLiYgy0EC"};

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.p284X.AbstractC38228a
            /* renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final void A03(C373575 c373575) {
                InterfaceC4807P0 interfaceC4807P02;
                C4964RX c4964rx;
                InterfaceC4807P0 interfaceC4807P03;
                interfaceC4807P02 = C5015SM.this.A0F;
                c4964rx = C5015SM.this.A0I;
                interfaceC4807P02.AB2(c4964rx.getDuration());
                if (C5015SM.this.A0P()) {
                    C5015SM.this.A0L();
                    return;
                }
                C5015SM c5015sm = C5015SM.this;
                String[] strArr = A01;
                if (strArr[6].charAt(31) == strArr[1].charAt(31)) {
                    throw new RuntimeException();
                }
                A01[2] = "b2r5SY6tJEDKh19k0rBQmCTxaUfC6Ghy";
                interfaceC4807P03 = c5015sm.A0F;
                interfaceC4807P03.AAf();
            }
        };
        this.A0K = abstractC4782Ob;
        C37998C c37998c = new C37998C(this);
        this.A0L = c37998c;
        this.A0C = c5371ya;
        this.A0R = new C4491Jr(c5371ya, c4427In);
        this.A0S = new C4475Jb(c5371ya);
        this.A0A = i6;
        this.A0V = z2;
        this.A09 = i3;
        this.A0B = i4;
        this.A0F = interfaceC4807P0;
        this.A08 = i5;
        this.A0U = z;
        this.A0G = new C4835PS(c5371ya, interfaceC4419If, super.A05);
        if (i4 == 1) {
            A00 = super.A05.A0u().A01();
        } else {
            A00 = super.A05.A0u().A00();
        }
        this.A00 = A00;
        C4964RX c4964rx = new C4964RX(c5371ya);
        this.A0I = c4964rx;
        c4964rx.getEventBus().A03(abstractC4631MA, abstractC4639MI, abstractC4651MU, abstractC4630M9, abstractC4782Ob, c37998c);
        this.A0J = new C373676(c5371ya, interfaceC4419If, c4964rx, abstractC5510aS.A11());
        A0C();
        c4964rx.setVideoURI(c37026q.A0S(super.A05.A0v().A0D().A08()));
        A0B();
        C5054Sz A05 = A05();
        this.A0D = A05;
        C4467JT c4467jt = new C4467JT(A05, 400, 100, 0);
        this.A0T = c4467jt;
        c4467jt.A3U(true, false);
        this.A0Q = new C4501K2(true);
        A0E();
        ViewOnClickListenerC5058T3 cTAButton = A05.getCTAButton();
        this.A0E = cTAButton;
        C4590LV.A0G(1001, cTAButton);
        A0A();
        A09();
        A05.bringToFront();
        if (C4403IP.A1X(c5371ya)) {
            c5371ya.A0A().AGA(c4964rx, super.A05.A11(), true);
        }
        if (C4403IP.A1Y(c5371ya)) {
            this.A0H = new C4843Pa(c5371ya, interfaceC4419If, c4964rx, super.A05.A11(), null);
        } else {
            this.A0H = null;
        }
    }

    private C5054Sz A05() {
        String A08;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(12);
        if (super.A05.A0O().equals(A08(37, 14, 125))) {
            A08 = EnumC4855Pm.A04.A02();
        } else {
            A08 = A08(0, 37, 58);
        }
        C5054Sz c5054Sz = new C5054Sz(this.A0C, A0b, super.A05.A0v().A0E().A00() == EnumC33881I.A05, getColors(), super.A05.A0v().A0F().A06(), A08, super.A07, super.A09, super.A0B, super.A08, super.A05.A0x());
        C4590LV.A0G(1008, c5054Sz);
        c5054Sz.A0C(this.A0B);
        addView(c5054Sz, layoutParams);
        c5054Sz.setInfo(super.A05.A0v().A0E(), super.A05.A0v().A0F(), super.A05.A11(), super.A05.A0z().A01(), null);
        return c5054Sz;
    }

    private void A09() {
        this.A0S.A06(-1, A0Z);
        C4475Jb c4475Jb = this.A0S;
        int i2 = A0h;
        c4475Jb.setPadding(i2, i2, i2, i2);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, A0g);
        layoutParams.addRule(12);
        addView(this.A0S, layoutParams);
    }

    private void A0A() {
        C4491Jr c4491Jr = this.A0R;
        int i2 = A0d;
        c4491Jr.setPadding(i2, i2, i2, i2);
        int i3 = A0e;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i3, i3);
        layoutParams.setMargins(0, AbstractC4613Ls.A00, A0c, 0);
        layoutParams.addRule(11);
        layoutParams.addRule(10);
        ViewGroup.LayoutParams videoViewParams = new RelativeLayout.LayoutParams(-1, -1);
        addView(this.A0I, videoViewParams);
        addView(this.A0R, layoutParams);
    }

    private void A0B() {
        postDelayed(new C5018SP(this), C4403IP.A0L(this.A0C));
    }

    private void A0C() {
        this.A0I.A0c(this.A0S);
        this.A0I.A0c(this.A0R);
        if (!TextUtils.isEmpty(super.A05.A0v().A0D().A07())) {
            C37176j c37176j = new C37176j(this.A0C);
            this.A0I.A0c(c37176j);
            c37176j.setImage(super.A05.A0v().A0D().A07());
        }
        this.A0I.A0c(new C37116Z(this.A0C));
    }

    private final void A0E() {
        View expandableLayout = this.A0D.getExpandableLayout();
        if (expandableLayout != null) {
            C4471JX c4471jx = this.A03;
            if (c4471jx != null) {
                this.A0Q.A0I(c4471jx);
            }
            C33921M A01 = super.A05.A0u().A01();
            this.A0Q.A0I(new C4469JV(this.A0D.getCTAButton(), IjkMediaCodecInfo.RANK_SECURE, -1, A01.A09(true)));
            int i2 = A0Z;
            int i3 = A0a;
            int i4 = A0Y;
            Drawable A08 = C4590LV.A08(i2, i3, i4);
            Drawable endDrawable = C4590LV.A05(A01.A08(true), i4);
            this.A0Q.A0I(new C4472JY(this.A0D.getCTAButton(), IjkMediaCodecInfo.RANK_SECURE, A08, endDrawable));
            this.A0Q.A0I(new C4470JW(expandableLayout, 150, false));
            this.A0Q.A9D(this.A0I);
            this.A0Q.A0H(IronSourceConstants.IS_AUCTION_FAILED);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0G(C373271 c373271) {
        if (this.A0I.getState() == EnumC4903QY.A02 && C4403IP.A1E(this.A0C)) {
            postDelayed(new C5017SO(this, c373271), DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC4803Ow
    public final void A0K() {
        C4546Kn c4546Kn = this.A01;
        if (c4546Kn != null) {
            c4546Kn.A07();
        }
        if (C4403IP.A1X(this.A0C)) {
            this.A0C.A0A().AFz(this.A0I);
        }
        C4843Pa c4843Pa = this.A0H;
        if (c4843Pa != null) {
            c4843Pa.A0A();
        }
        C4964RX c4964rx = this.A0I;
        if (c4964rx != null) {
            c4964rx.getEventBus().A04(this.A0O, this.A0N, this.A0M, this.A0P, this.A0K, this.A0L);
            C4590LV.A0H(this.A0I);
            this.A0I.A0V();
        }
        this.A0J.A0g();
        View[] viewArr = new View[3];
        viewArr[0] = this.A0I;
        C4475Jb c4475Jb = this.A0S;
        String[] strArr = A0X;
        if (strArr[0].length() == strArr[3].length()) {
            throw new RuntimeException();
        }
        A0X[2] = "4e1dr9g4n9kT22ZIdoKy0n8REVoGbgbF";
        viewArr[1] = c4475Jb;
        viewArr[2] = this.A0R;
        C4590LV.A0Z(viewArr);
        super.A0B.A0V();
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC4803Ow
    public final void A0L() {
        this.A0C.A0E().A4C();
        this.A04 = true;
        C4590LV.A0T(this);
        C4590LV.A0H(this.A0I);
        C4590LV.A0Z(this.A0I, this.A0S, this.A0R);
        Pair<EnumC4834PR, View> A03 = this.A0G.A03(this.A0E);
        View view = (View) A03.second;
        C4590LV.A0G(IronSourceConstants.RV_API_HAS_AVAILABILITY_TRUE, view);
        switch (C4804Ox.A00[((EnumC4834PR) A03.first).ordinal()]) {
            case 1:
                this.A0D.setVisibility(0);
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
                layoutParams.setMargins(0, AbstractC4613Ls.A00, 0, 0);
                layoutParams.addRule(2, this.A0D.getId());
                addView(view, layoutParams);
                break;
            case 2:
                C4590LV.A0Z(this.A0D);
                RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -1);
                int i2 = A0f;
                layoutParams2.setMargins(i2, i2, i2, i2);
                addView(view, layoutParams2);
                break;
        }
        if (this.A08 == 0 && this.A0U) {
            if (this.A0V) {
                this.A0F.AG5();
            }
            C4546Kn c4546Kn = new C4546Kn(this.A0A, 100.0f, 100L, new Handler(Looper.getMainLooper()), new C5016SN(this));
            this.A01 = c4546Kn;
            c4546Kn.A08();
            return;
        }
        this.A05 = true;
        this.A0F.ACw(true);
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC4803Ow
    public final void A0M() {
        this.A0I.A0b(EnumC4852Pj.A02, 20);
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC4803Ow
    public final void A0N(boolean z) {
        C4546Kn c4546Kn = this.A01;
        if (c4546Kn != null) {
            c4546Kn.A07();
        }
        if (this.A0I.A0i()) {
            return;
        }
        this.A02 = this.A0I.getVideoStartReason();
        this.A06 = z;
        this.A0I.A0e(false, 13);
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC4803Ow
    public final void A0O(boolean z) {
        EnumC4852Pj enumC4852Pj;
        C4546Kn c4546Kn = this.A01;
        if (c4546Kn != null && !c4546Kn.A06()) {
            C4546Kn c4546Kn2 = this.A01;
            if (A0X[5].charAt(17) != 'S') {
                throw new RuntimeException();
            }
            String[] strArr = A0X;
            strArr[7] = "pObqmm4LdTsqTcUgL7kozPbufRCkwYZC";
            strArr[6] = "5szeP9lNqMFVM0rzjOQcuK8NUDwg7u3G";
            c4546Kn2.A08();
        }
        if (this.A04 || this.A0I.getState() == EnumC4903QY.A06 || (enumC4852Pj = this.A02) == null) {
            return;
        }
        if (!this.A06 || z) {
            this.A0I.A0b(enumC4852Pj, 19);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC4803Ow
    public final boolean A0P() {
        if (this.A08 != 2 && super.A05.A0v().A0O() && !this.A04) {
            return true;
        }
        return false;
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC4803Ow
    public final boolean A0Q() {
        return this.A04;
    }

    public C33921M getColors() {
        return this.A00;
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC4803Ow
    public C4806Oz getFullScreenAdStyle() {
        return new C4806Oz(true, C4806Oz.A06, super.A05.A0u().A01(), ViewOnClickListenerC5058T3.A08(super.A05), super.A05.A0u().A01().A07(true), super.A05.A0v().A0D().A07());
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC4803Ow
    public C4582LN getTouchDataRecorder() {
        return super.A08;
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC4803Ow, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        C33921M A00;
        super.onConfigurationChanged(configuration);
        if (!this.A04) {
            if (configuration.orientation == 1) {
                A00 = super.A05.A0u().A01();
            } else {
                C337919 A0u = super.A05.A0u();
                if (A0X[4].charAt(4) != 'R') {
                    throw new RuntimeException();
                }
                A0X[1] = "uYIsd2DhsQ91Wp0xmXJ9348eeMLtSRMf";
                A00 = A0u.A00();
            }
            this.A00 = A00;
            this.A0E.setViewShowsOverMedia(true);
            this.A0E.setUpButtonColors(this.A00);
            this.A0D.A0C(configuration.orientation);
        }
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
        View expandableLayout = this.A0D.getExpandableLayout();
        if (expandableLayout != null && z && this.A03 == null) {
            C4471JX c4471jx = new C4471JX(expandableLayout, IjkMediaCodecInfo.RANK_SECURE, expandableLayout.getHeight(), 0);
            this.A03 = c4471jx;
            this.A0Q.A0I(c4471jx);
            this.A0Q.A0G();
        }
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z) {
            A0O(false);
        } else {
            A0N(false);
        }
    }
}
