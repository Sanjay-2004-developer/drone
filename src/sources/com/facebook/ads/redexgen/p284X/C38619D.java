package com.facebook.ads.redexgen.p284X;

import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.facebook.ads.redexgen.X.9D */
/* loaded from: assets/audience_network.dex */
public final class C38619D extends AbstractC5053Sy implements InterfaceC4632MB {
    public static byte[] A0F;
    public static String[] A0G = {"QUFYIN7o4MSHfMbcaqgxGqdg8oING", "Qixa92rp7KQSHPhBId3L5m9SXc6gxNRP", "TUKhftCqFUFv9xNbjbPA3CLhBIkdW", "aNiMBj1VMT3xct4Co4hWzqTsg", "QYSCqyZ4CS", "VjIbmM2G6pRRrYhuKIf6SOzC6eQUF7eo", "KFJXOgKoK7JNlCBWMf", "dachHr6cLZKwbIDqTeRsc0FgbmZCJ"};
    public View A00;
    public View A01;
    public C5371YA A02;
    public C4546Kn A03;
    public AbstractC4613Ls A04;
    public C4835PS A05;
    public C4467JT A06;
    public boolean A07;
    public boolean A08;
    public final InterfaceC4614Lt A09;
    public final InterfaceC4724Nf A0A;
    public final C4725Ng A0B;
    public final C4964RX A0C;
    public final C4475Jb A0D;
    public final AtomicBoolean A0E;

    public static String A03(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A0F, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] - i4) - 13);
        }
        return new String(copyOfRange);
    }

    public static void A08() {
        A0F = new byte[]{-53, -60, -39, -56, -30, -42, -41, -60, -43, -41, -52, -47, -54, -30, -60, -47, -52, -48, -60, -41, -52, -46, -47, -42, -30, -45, -49, -60, -36, -56, -57, -51, -48, -44, -58, -32, -45, -58, -40, -62, -45, -59, -32, -44, -60, -45, -58, -58, -49, -32, -44, -55, -48, -40, -49, -53, -75, -57, -45, -71, -62, -72, -45, -73, -75, -58, -72, -45, -57, -68, -61, -53, -62};
    }

    static {
        A08();
    }

    public C38619D(C4744Nz c4744Nz) {
        super(c4744Nz, false);
        this.A0E = new AtomicBoolean(false);
        this.A08 = false;
        this.A07 = false;
        this.A02 = c4744Nz.A05();
        this.A04 = c4744Nz.A08();
        View view = new View(this.A02);
        this.A01 = view;
        C4590LV.A0K(view);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(0, 0);
        layoutParams.addRule(13);
        addView(this.A01, layoutParams);
        A05();
        InterfaceC4614Lt A09 = c4744Nz.A09();
        this.A09 = A09;
        C4734Np.A00(c4744Nz.A05(), this, getAdInfo().A0D().A07());
        C4964RX A01 = A01(c4744Nz);
        this.A0C = A01;
        getAdDetailsView().bringToFront();
        C4475Jb A02 = A02(c4744Nz);
        this.A0D = A02;
        A13();
        this.A05 = new C4835PS(this.A02, c4744Nz.A06(), getAdDataBundle());
        C5051Sw c5051Sw = new C5051Sw(this);
        this.A0A = c5051Sw;
        this.A0B = new C4725Ng(c4744Nz, getAdDataBundle(), A01, A02, getAdDetailsView(), A09, c5051Sw);
        if (C4403IP.A19(getAdContextWrapper())) {
            C4707NO.A00(A01.getVideoImplView(), C4403IP.A1A(getAdContextWrapper()), new ViewOnClickListenerC4746O1(this));
        }
    }

    private C4964RX A01(C4744Nz c4744Nz) {
        C4964RX c4964rx = (C4964RX) c4744Nz.A02();
        int A12 = A12(c4744Nz.A08());
        ImageView imageView = (ImageView) c4744Nz.A03();
        int i2 = AbstractC5053Sy.A0D;
        int i3 = AbstractC5053Sy.A0D;
        int toolbarHeight = AbstractC5053Sy.A0D;
        imageView.setPadding(i2, i3, toolbarHeight, AbstractC5053Sy.A0D);
        int toolbarHeight2 = AbstractC5053Sy.A0E;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(toolbarHeight2, AbstractC5053Sy.A0E);
        int toolbarHeight3 = AbstractC5053Sy.A0C;
        layoutParams.setMargins(0, A12, toolbarHeight3, 0);
        layoutParams.addRule(11);
        layoutParams.addRule(10);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams2.addRule(13);
        addView(c4964rx, layoutParams2);
        c4964rx.addView(imageView, layoutParams);
        return c4964rx;
    }

    private C4475Jb A02(C4744Nz c4744Nz) {
        C4475Jb A0A = c4744Nz.A0A();
        A0A.A06(-1, AbstractC5053Sy.A09);
        A0A.setPadding(AbstractC5053Sy.A0H, AbstractC5053Sy.A0H, AbstractC5053Sy.A0H, AbstractC5053Sy.A0H);
        RelativeLayout.LayoutParams progressBarLayoutParams = new RelativeLayout.LayoutParams(-1, AbstractC5053Sy.A0G);
        progressBarLayoutParams.addRule(12);
        addView(A0A, progressBarLayoutParams);
        return A0A;
    }

    private void A04() {
        if (getAnimationPlugin() != null) {
            getAnimationPlugin().A0E();
            this.A0C.A0d(getAnimationPlugin());
        }
    }

    private void A05() {
        AbstractC4613Ls abstractC4613Ls = this.A04;
        if (abstractC4613Ls == null) {
            return;
        }
        this.A06 = new C4467JT(abstractC4613Ls, 400, -abstractC4613Ls.getToolbarHeight(), 0);
    }

    private void A06() {
        new C4427In(getAdDataBundle().A11(), getAdEventManager()).A04(EnumC4426Im.A0r, null);
        if (!getAdInfo().A0O()) {
            return;
        }
        this.A0E.set(true);
        C4590LV.A0T(this);
        C4590LV.A0H(this.A0C);
        C4590LV.A0Z(this.A0C, this.A0D, this.A0B, this.A00);
        C4590LV.A0L(this.A04);
        C4835PS c4835ps = this.A05;
        ViewOnClickListenerC5058T3 ctaButton = getCtaButton();
        String[] strArr = A0G;
        if (strArr[2].length() != strArr[0].length()) {
            throw new RuntimeException();
        }
        A0G[3] = "FxfG3zWETYKhpCEsP1aqGpvXk";
        Pair<EnumC4834PR, View> A03 = c4835ps.A03(ctaButton);
        this.A00 = (View) A03.second;
        switch (C4747O2.A00[((EnumC4834PR) A03.first).ordinal()]) {
            case 1:
                getAdDetailsView().setVisibility(0);
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
                layoutParams.setMargins(0, A12(this.A04), 0, 0);
                layoutParams.addRule(2, getAdDetailsView().getId());
                addView(this.A00, layoutParams);
                break;
            case 2:
                C4590LV.A0Z(getAdDetailsView());
                RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -1);
                layoutParams2.setMargins(AbstractC5053Sy.A0F, AbstractC5053Sy.A0F, AbstractC5053Sy.A0F, AbstractC5053Sy.A0F);
                addView(this.A00, layoutParams2);
                break;
        }
        if (getAdInfo().A0G().A00() >= 0) {
            this.A07 = true;
            AbstractC4613Ls abstractC4613Ls = this.A04;
            if (abstractC4613Ls != null) {
                abstractC4613Ls.setToolbarActionMode(2);
                this.A04.setProgressImmediate(0.0f);
            }
            C4546Kn c4546Kn = new C4546Kn((int) getAdInfo().A0G().A00(), 20.0f, 20L, new Handler(Looper.getMainLooper()), new C5050Sv(this));
            this.A03 = c4546Kn;
            c4546Kn.A08();
        }
    }

    private void A07() {
        C4467JT c4467jt = this.A06;
        if (c4467jt != null) {
            c4467jt.A3U(true, false);
        }
        if (getAdDetailsAnimation() != null) {
            getAdDetailsAnimation().A3U(true, false);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC4740Nv
    public final void A0B(C373575 c373575) {
        super.A0B(c373575);
        A06();
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC4740Nv
    public final void A0C(C373271 c373271) {
        super.A0C(c373271);
        int videoLengthMs = c373271.A00();
        int duration = this.A0C.getDuration() - videoLengthMs;
        if (getAnimationPlugin() != null) {
            int videoLengthMs2 = A0G[1].charAt(18);
            if (videoLengthMs2 != 51) {
                throw new RuntimeException();
            }
            A0G[5] = "xiBnzSw2W6K3rvYkwdUGMYXv5m3ZqRWR";
            if (duration < 3000 && getAnimationPlugin().A0J()) {
                getAnimationPlugin().A0F();
            }
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC4740Nv
    public final void A0u() {
        super.A0u();
        A04();
        this.A04 = null;
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC5053Sy, com.facebook.ads.redexgen.p284X.AbstractC4740Nv
    public final void A0z(C33831D c33831d, String str, double d2, Bundle bundle) {
        super.A0z(c33831d, str, d2, bundle);
        if (bundle == null) {
            bundle = new Bundle();
        }
        if (!bundle.getBoolean(A03(0, 31, 118), false)) {
            A07();
        }
        if (bundle.getBoolean(A03(55, 18, 103), false)) {
            A06();
        }
        if (bundle.getBoolean(A03(31, 24, 116), false)) {
            C4725Ng c4725Ng = this.A0B;
            if (A0G[1].charAt(18) != '3') {
                throw new RuntimeException();
            }
            String[] strArr = A0G;
            strArr[2] = "jjtMTZWEM7Dg1szUnnnmuTjwvMhej";
            strArr[0] = "cexdZia4vusGbXInA5fVVHDcQrSB4";
            c4725Ng.A07(this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC4740Nv
    public final boolean A10() {
        return true;
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC4740Nv
    public final boolean A11(boolean z) {
        if (z && !this.A08) {
            boolean z2 = this.A0E.get();
            String[] strArr = A0G;
            if (strArr[7].length() != strArr[4].length()) {
                String[] strArr2 = A0G;
                strArr2[2] = "IfEmWBIDBUNw5tL7YhS4lNzldGhzw";
                strArr2[0] = "8CoNQoXVMdzgwU1krh95bRLsSKKH4";
                if (!z2) {
                    this.A0B.A07(this);
                    return true;
                }
            }
            throw new RuntimeException();
        }
        boolean A0O = getAdInfo().A0O();
        if (A0G[5].charAt(17) != 'k') {
            A0G[1] = "YRUjLZqfjvY5EOxU383ujQcW8j7gUgor";
            if (A0O && !this.A0E.get()) {
                this.A0C.A0a(EnumC4847Pe.A08);
                return true;
            }
            return false;
        }
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC5053Sy
    public final void A13() {
        super.A13();
        if (getAnimationPlugin() != null) {
            getAnimationPlugin().A9D(this.A0C);
        }
    }

    public final boolean A14() {
        return getAdInfo().A0O();
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC4740Nv
    public int getCloseButtonStyle() {
        if (this.A07) {
            return 2;
        }
        if (A14() && !this.A0E.get()) {
            return 1;
        }
        return super.getCloseButtonStyle();
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC5053Sy, com.facebook.ads.redexgen.p284X.AbstractC4740Nv, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }
}
