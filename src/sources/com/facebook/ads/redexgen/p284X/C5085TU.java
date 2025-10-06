package com.facebook.ads.redexgen.p284X;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.facebook.ads.internal.view.FullScreenAdToolbar;
import java.text.NumberFormat;
import java.util.Arrays;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.facebook.ads.redexgen.X.TU */
/* loaded from: assets/audience_network.dex */
public final class C5085TU extends RelativeLayout implements InterfaceC4615Lu {
    public static byte[] A0Z;
    public static String[] A0a = {"57rzzR6raHrat8cHk0n2c9utIvWN6OL8", "vZo4DQACnHxpUIABCEPhLIrXR", "3pKkUgRnbq5D8", "3oPHUcYdGBLGT6sjvwgTS6nCZs8dHXKK", "yMOWmEDq6oq3Yf8aoY", "BRjJ0geTmUVj6Aeo1VqVThKYcHpwhF7A", "bCnfD5Zsza6fNT9UI62TNCVdI9Gt63Qd", "0XbQU4AacrxlEwxF12eBigHvJ8"};
    public static final int A0b;
    public static final int A0c;
    public static final int A0d;
    public static final int A0e;
    public static final int A0f;
    public static final int A0g;
    public static final int A0h;
    public static final int A0i;
    public static final int A0j;
    public static final RelativeLayout.LayoutParams A0k;
    public View A00;
    public RelativeLayout A01;
    public RelativeLayout A02;
    public Toast A03;
    public C36345J A04;
    public C4546Kn A05;
    public ViewOnClickListenerC5058T3 A06;
    public C4830PN A07;
    public C4837PU A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;
    public final AbstractC5510aS A0G;
    public final C34051Z A0H;
    public final InterfaceC36325H A0I;
    public final C5371YA A0J;
    public final InterfaceC4419If A0K;
    public final C4427In A0L;
    public final C4546Kn A0M;
    public final ViewOnSystemUiVisibilityChangeListenerC4577LI A0N;
    public final InterfaceC4614Lt A0O;
    public final InterfaceC4643MM A0P;
    public final InterfaceC4724Nf A0Q;
    public final C4725Ng A0R;
    public final C4835PS A0S;
    public final AtomicBoolean A0T;
    public final AtomicBoolean A0U;
    public final boolean A0V;
    public final boolean A0W;
    public final boolean A0X;
    public final AbstractC4613Ls A0Y;

    public static String A0E(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A0Z, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] - i4) - 40);
        }
        return new String(copyOfRange);
    }

    public static void A0P() {
        A0Z = new byte[]{-110, -97, -94, -70, -84, -86, -70, -92, 4, 13, 10, 4, 12, 0, 16, 19, 10, 8, 10, 15, -77, -68, -71, -77, -69, -81, -61, -65, -59, -62, -77, -75, -11, -6, 0, -15, -2, -1, 0, -11, 0, -11, -19, -8, -55, -68, -49, -60, -47, -64, -70, -66, -57, -60, -66, -58, -43, -47, -58, -56, -54, -46, -54, -45, -39, -65, -78, -60, -82, -65, -79, -78, -79, -84, -61, -74, -79, -78, -68, -80, -98, -101, -81, -94, -98, -80, -104, -100, -91, -94, -100, -92};
    }

    static {
        A0P();
        A0i = (int) (C4553Ku.A02 * 64.0f);
        A0d = (int) (C4553Ku.A02 * 16.0f);
        A0j = (int) (C4553Ku.A02 * 12.0f);
        A0b = (int) (C4553Ku.A02 * 10.0f);
        A0k = new RelativeLayout.LayoutParams(-1, -1);
        A0e = (int) (C4553Ku.A02 * 48.0f);
        A0f = (int) (C4553Ku.A02 * 16.0f);
        A0h = (int) (C4553Ku.A02 * 14.0f);
        A0g = C34712d.A01(-1, 77);
        A0c = (int) (C4553Ku.A02 * 8.0f);
    }

    public C5085TU(C5371YA c5371ya, InterfaceC4419If interfaceC4419If, InterfaceC4614Lt interfaceC4614Lt, AbstractC5510aS abstractC5510aS, String str, InterfaceC4643MM interfaceC4643MM) {
        super(c5371ya);
        int A07;
        this.A0I = new C5093Tc(this);
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        this.A0U = atomicBoolean;
        this.A0T = new AtomicBoolean(false);
        this.A0D = false;
        this.A0F = true;
        this.A0B = false;
        this.A09 = false;
        this.A0J = c5371ya;
        this.A0O = interfaceC4614Lt;
        this.A0K = interfaceC4419If;
        this.A0G = abstractC5510aS;
        C34051Z A06 = abstractC5510aS.A0v().A0D().A06();
        this.A0H = A06;
        this.A0L = new C4427In(abstractC5510aS.A11(), interfaceC4419If);
        this.A0P = interfaceC4643MM;
        this.A08 = new C4837PU(c5371ya, interfaceC4643MM, str, interfaceC4614Lt);
        this.A0C = abstractC5510aS.A0v().A0M() && abstractC5510aS.A0v().A0D().A02() > 0;
        boolean A0A = abstractC5510aS.A0v().A0D().A0A();
        this.A0X = A0A;
        if (A06 == null) {
            interfaceC4614Lt.A3z(interfaceC4643MM.A6r());
            interfaceC4614Lt.A3z(interfaceC4643MM.A6n());
        }
        if (this.A0C && A0A) {
            A07 = abstractC5510aS.A0v().A0D().A02();
        } else {
            A07 = A06.A07();
        }
        atomicBoolean.set(!A06.A0I());
        C5093Tc c5093Tc = null;
        this.A0M = new C4546Kn(A07, new C5087TW(this, c5093Tc));
        boolean A2J = C4403IP.A2J(c5371ya);
        this.A0W = A2J;
        this.A0V = C4403IP.A0l(c5371ya);
        FullScreenAdToolbar A072 = A07();
        this.A0Y = A072;
        this.A0S = new C4835PS(c5371ya, interfaceC4419If, abstractC5510aS);
        if (!A2J) {
            C4590LV.A0M(this, -14473425);
        } else {
            C4734Np.A00(c5371ya, this, abstractC5510aS.A0v().A0D().A07());
        }
        ViewOnSystemUiVisibilityChangeListenerC4577LI viewOnSystemUiVisibilityChangeListenerC4577LI = new ViewOnSystemUiVisibilityChangeListenerC4577LI(this);
        this.A0N = viewOnSystemUiVisibilityChangeListenerC4577LI;
        viewOnSystemUiVisibilityChangeListenerC4577LI.A05(EnumC4576LH.A03);
        if (C4403IP.A1m(c5371ya)) {
            A072.setProgressSpinnerInvisible(true);
        }
        HashMap hashMap = new HashMap();
        hashMap.put(A0E(56, 9, 61), interfaceC4643MM.A7X());
        this.A07 = new C4830PN(c5371ya, abstractC5510aS, A06, interfaceC4419If, new C5086TV(this, c5093Tc), hashMap);
        A0L();
        interfaceC4614Lt.A3Q(this, new RelativeLayout.LayoutParams(-1, -1));
        A0I();
        C5092Tb c5092Tb = new C5092Tb(this);
        this.A0Q = c5092Tb;
        this.A0R = new C4725Ng(c5371ya, A072, abstractC5510aS, (C4964RX) null, interfaceC4614Lt, c5092Tb, this.A06, this.A01, this.A07);
    }

    private FullScreenAdToolbar A07() {
        FullScreenAdToolbar fullScreenAdToolbar = new FullScreenAdToolbar(this.A0J, this.A0O, this.A0L, 0, this.A0G.A0p());
        fullScreenAdToolbar.setFullscreen(true);
        fullScreenAdToolbar.A06(this.A0G.A0u().A01(), ViewOnClickListenerC5058T3.A08(this.A0G));
        fullScreenAdToolbar.setPageDetailsVisible(false);
        fullScreenAdToolbar.setPageDetails(this.A0G.A0z(), this.A0G.A11(), this.A0H.A07(), this.A0G.A10());
        fullScreenAdToolbar.setToolbarListener(new C5089TY(this));
        return fullScreenAdToolbar;
    }

    private ViewOnClickListenerC5058T3 A09() {
        C4830PN c4830pn = this.A07;
        if (c4830pn == null || c4830pn.getViewabilityChecker() == null || this.A07.getTouchDataRecorder() == null) {
            return null;
        }
        ViewOnClickListenerC5058T3 button = new ViewOnClickListenerC5058T3(this.A0J, this.A0P.A6M(), this.A0G.A0u().A01(), this.A0K, this.A0O, this.A07.getViewabilityChecker(), this.A07.getTouchDataRecorder(), this.A0G.A0x());
        C4590LV.A0K(button);
        button.setText(this.A0G.A0v().A0F().A04());
        button.setTextSize(14.0f);
        button.setIncludeFontPadding(false);
        int i2 = A0b;
        button.setPadding(i2, i2, i2, i2);
        if (!this.A0W) {
            C4590LV.A0N(button, 8);
        }
        button.setOnClickListener(new ViewOnClickListenerC4626M5(this));
        return button;
    }

    private C4733No A0C() {
        C4733No c4733No = new C4733No(this.A0J, this.A0G.A0u().A01(), true, 16, 14, 0);
        c4733No.A03(this.A0G.A0v().A0E().A06(), this.A0G.A0v().A0E().A05(), null, false, true);
        TextView descriptionTv = c4733No.getDescriptionTextView();
        descriptionTv.setAlpha(0.8f);
        descriptionTv.setMaxLines(1);
        descriptionTv.setEllipsize(TextUtils.TruncateAt.END);
        TextView descriptionTv2 = c4733No.getTitleTextView();
        descriptionTv2.setMaxLines(1);
        descriptionTv2.setEllipsize(TextUtils.TruncateAt.END);
        return c4733No;
    }

    private void A0H() {
        int i2 = A0e;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i2, i2);
        layoutParams.addRule(15);
        layoutParams.addRule(9);
        C4727Ni c4727Ni = new C4727Ni(this.A0J);
        C4590LV.A0M(c4727Ni, 0);
        C4590LV.A0K(c4727Ni);
        new AsyncTaskC5063T8(c4727Ni, this.A0J).A05(i2, i2).A07(this.A0G.A0z().A01());
        TextView textView = new TextView(this.A0J);
        C4590LV.A0K(textView);
        textView.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        textView.setTextColor(this.A0G.A0u().A01().A06(true));
        textView.setText(this.A0G.A0v().A0E().A06());
        textView.setTextSize(16.0f);
        textView.setMaxLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        C4729Nk c4729Nk = new C4729Nk(this.A0J, A0h, 5, A0g, -1);
        c4729Nk.setGravity(16);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -1);
        TextView textView2 = new TextView(this.A0J);
        textView2.setTextColor(this.A0G.A0u().A01().A06(true));
        textView2.setGravity(16);
        textView2.setIncludeFontPadding(false);
        LinearLayout.LayoutParams starRatingContainerParams = new LinearLayout.LayoutParams(-2, -1);
        int i3 = A0c;
        starRatingContainerParams.leftMargin = i3;
        LinearLayout linearLayout = new LinearLayout(this.A0J);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, A0f);
        layoutParams3.topMargin = i3 / 2;
        layoutParams3.addRule(3, textView.getId());
        linearLayout.addView(c4729Nk, layoutParams2);
        linearLayout.addView(textView2, starRatingContainerParams);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams4.leftMargin = i3;
        layoutParams4.addRule(1, c4727Ni.getId());
        layoutParams4.addRule(15);
        RelativeLayout relativeLayout = new RelativeLayout(getContext());
        relativeLayout.addView(linearLayout, layoutParams3);
        relativeLayout.addView(textView);
        RelativeLayout relativeLayout2 = this.A02;
        if (relativeLayout2 != null) {
            relativeLayout2.removeAllViews();
            RelativeLayout relativeLayout3 = this.A02;
            if (A0a[4].length() != 18) {
                throw new RuntimeException();
            }
            A0a[4] = "bsFsSO04IJ4eZVQxRT";
            relativeLayout3.addView(relativeLayout, layoutParams4);
            this.A02.addView(c4727Ni, layoutParams);
        }
        if (TextUtils.isEmpty(this.A0G.A0v().A0E().A03())) {
            linearLayout.setVisibility(8);
            return;
        }
        linearLayout.setVisibility(0);
        c4729Nk.setRating(Float.parseFloat(this.A0G.A0v().A0E().A03()));
        if (this.A0G.A0v().A0E().A02() == null) {
            return;
        }
        textView2.setText(A0E(0, 1, 66) + NumberFormat.getNumberInstance().format(Integer.parseInt(this.A0G.A0v().A0E().A02())) + A0E(1, 1, 78));
    }

    private void A0I() {
        if (this.A0H.A0I()) {
            A0K();
        } else {
            A0N();
        }
        if (Build.VERSION.SDK_INT >= 19) {
            this.A0N.A05(EnumC4576LH.A04);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0J() {
        this.A0E = true;
        if (this.A0G.A0v().A0M()) {
            this.A08.A05();
            this.A0O.A40(this.A0P.A5o(), new C373575(0, 0));
            if (this.A0A) {
                boolean z = this.A0W;
                if (A0a[4].length() != 18) {
                    throw new RuntimeException();
                }
                String[] strArr = A0a;
                strArr[1] = "I0JtICznoezMzS0InHXj65Cim";
                strArr[2] = "YxqOCBuXvZfwM";
                if (!z) {
                    C4715NW.A03(this.A0J, this.A07.getViewabilityChecker(), this.A07.getTouchDataRecorder(), this.A0K, this.A0G.A0v().A0F(), this.A0G.A11(), this.A0G.A0x());
                }
            }
        }
    }

    private void A0K() {
        C4810P3 A0B = new C4808P1(this.A0J, this.A0G.A0v().A0E(), this.A0G.A0z()).A08(this.A0G.A0u().A01()).A0A(this.A0H.A0G()).A09(this.A0H.A0D()).A07(2000).A0B();
        C4429Ip.A04(A0B, this.A0L, EnumC4426Im.A0U);
        addView(A0B, A0k);
        A0B.A04(new C5091Ta(this));
    }

    private void A0L() {
        this.A06 = A09();
        RelativeLayout relativeLayout = new RelativeLayout(getContext());
        this.A01 = relativeLayout;
        C4590LV.A0K(relativeLayout);
        RelativeLayout.LayoutParams iconAndMetaDataContainerParams = new RelativeLayout.LayoutParams(-2, -2);
        int i2 = A0d;
        int i3 = A0j;
        iconAndMetaDataContainerParams.setMargins(i2, i3, i2, i3);
        iconAndMetaDataContainerParams.addRule(12);
        RelativeLayout relativeLayout2 = new RelativeLayout(getContext());
        this.A02 = relativeLayout2;
        C4590LV.A0K(relativeLayout2);
        if (this.A0V) {
            A0H();
        } else {
            RelativeLayout relativeLayout3 = this.A02;
            C4733No A0C = A0C();
            RelativeLayout.LayoutParams appMetadataLayoutParams = new RelativeLayout.LayoutParams(-2, -2);
            relativeLayout3.addView(A0C, appMetadataLayoutParams);
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(0, 0, i2, 0);
        this.A01.addView(this.A02, layoutParams);
        ViewOnClickListenerC5058T3 viewOnClickListenerC5058T3 = this.A06;
        if (viewOnClickListenerC5058T3 != null) {
            layoutParams.addRule(0, viewOnClickListenerC5058T3.getId());
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams2.addRule(11);
            layoutParams2.addRule(6, this.A02.getId());
            layoutParams2.addRule(8, this.A02.getId());
            this.A01.addView(this.A06, layoutParams2);
        }
        C4590LV.A0K(this.A0Y);
        RelativeLayout.LayoutParams adWebViewParams = new RelativeLayout.LayoutParams(-1, -2);
        adWebViewParams.addRule(10);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams3.setMargins(i2, 0, i2, 0);
        layoutParams3.addRule(3, this.A0Y.getId());
        layoutParams3.addRule(2, this.A01.getId());
        this.A0Y.setVisibility(4);
        this.A07.setVisibility(4);
        this.A01.setVisibility(4);
        addView(this.A0Y, adWebViewParams);
        addView(this.A07, layoutParams3);
        addView(this.A01, iconAndMetaDataContainerParams);
        if (this.A0H.A0J()) {
            this.A07.A0B();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0M() {
        new C4427In(this.A0G.A11(), this.A0K).A04(EnumC4426Im.A0r, null);
        this.A0T.set(true);
        C4590LV.A0T(this);
        C4590LV.A0H(this.A07);
        C4590LV.A0Z(this.A0R, this.A00, this.A07);
        C4590LV.A0L(this.A0Y);
        C4590LV.A0L(this.A06);
        Pair<EnumC4834PR, View> A03 = this.A0S.A03(this.A06);
        this.A00 = (View) A03.second;
        switch (C4627M6.A00[((EnumC4834PR) A03.first).ordinal()]) {
            case 1:
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
                layoutParams.setMargins(0, this.A0Y.getToolbarHeight(), 0, 0);
                C4590LV.A0L(this.A01);
                RelativeLayout relativeLayout = this.A01;
                if (relativeLayout != null) {
                    int id = relativeLayout.getId();
                    if (A0a[5].charAt(2) == 'm') {
                        throw new RuntimeException();
                    }
                    A0a[0] = "6k4i0rLafWNu6HrnPvo1bAEbeaagXJGg";
                    layoutParams.addRule(2, id);
                }
                addView(this.A00, layoutParams);
                return;
            case 2:
                RelativeLayout relativeLayout2 = this.A01;
                if (relativeLayout2 != null) {
                    C4590LV.A0Z(relativeLayout2);
                }
                addView(this.A00, new RelativeLayout.LayoutParams(-1, -1));
                return;
            default:
                return;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0N() {
        C4590LV.A0T(this);
        if (!this.A0H.A0J()) {
            C4830PN c4830pn = this.A07;
            if (A0a[4].length() != 18) {
                throw new RuntimeException();
            }
            String[] strArr = A0a;
            strArr[1] = "xj34PAIXy0BC0JvFurkBkOtWc";
            strArr[2] = "hWQrQPNffHRqy";
            c4830pn.A0B();
        }
        this.A0Y.setVisibility(0);
        this.A07.setVisibility(0);
        RelativeLayout relativeLayout = this.A01;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(0);
        }
        if (this.A06 != null && this.A0G.A0s() > 0 && this.A05 == null) {
            C4546Kn c4546Kn = new C4546Kn(this.A0G.A0s(), new C5090TZ(this));
            this.A05 = c4546Kn;
            c4546Kn.A08();
        }
        this.A0M.A08();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0O() {
        Toast toast = this.A03;
        if (toast != null && toast.getView().getWindowVisibility() == 0) {
            return;
        }
        this.A03 = Toast.makeText(getContext(), this.A0H.A0C(), 1);
        A0Q((int) this.A0M.A04());
        this.A03.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0Q(int i2) {
        String valueOf = String.valueOf(i2);
        Toast toast = this.A03;
        String A0C = this.A0H.A0C();
        String progress = A0E(2, 6, 31);
        C4590LV.A0Y(toast, A0C.replace(progress, valueOf), 49, 0, A0i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0X(boolean z, String str) {
        this.A0B = true;
        HashMap hashMap = new HashMap();
        hashMap.put(A0E(8, 12, 121), z ? A0E(79, 13, 17) : A0E(44, 12, 51));
        hashMap.put(A0E(20, 12, 40), str);
        C4715NW c4715nw = new C4715NW(this.A0J, this.A0P.A6M(), this.A07.getViewabilityChecker(), this.A07.getTouchDataRecorder(), this.A0K, this.A0G.A0x(), this.A0O);
        if (!this.A0W) {
            boolean z2 = !this.A0M.A05();
            c4715nw.A0A(!z2);
            c4715nw.A08(this.A0G.A11(), this.A0G.A0v().A0F().A05(), hashMap);
            if (z2) {
                new Handler(Looper.getMainLooper()).post(new C5088TX(this));
            }
            this.A0A = true;
            return;
        }
        c4715nw.A08(this.A0G.A11(), this.A0G.A0v().A0F().A05(), hashMap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean A0Y() {
        if (!this.A0G.A0O().equals(A0E(65, 14, 37))) {
            if (this.A0G.A0O().equals(A0E(32, 12, 100))) {
                AbstractC5510aS abstractC5510aS = this.A0G;
                if (A0a[4].length() != 18) {
                    throw new RuntimeException();
                }
                A0a[0] = "r5y7OBqhAYVA47bIfl4AlIWKO2XfiX80";
                if (abstractC5510aS.A0v().A0O()) {
                }
            }
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean A0Z() {
        return this.A0X && !this.A0D && !this.A0F && this.A0H.A07() < this.A0G.A0v().A0D().A02();
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4615Lu
    public final void A9C(Intent intent, Bundle bundle, C36345J c36345j) {
        this.A04 = c36345j;
        c36345j.A0N(this.A0I);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4615Lu
    public final void ACJ(boolean z) {
        this.A0M.A07();
        this.A09 = true;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4615Lu
    public final void ACj(boolean z) {
        if (this.A0X && this.A0F) {
            return;
        }
        boolean z2 = this.A0D;
        if (A0a[5].charAt(2) == 'm') {
            throw new RuntimeException();
        }
        A0a[0] = "UQp6GtSKm4mkcrS1rXAjxFqYQJcA6U4M";
        if (!z2 && this.A0U.get() && !this.A0M.A06()) {
            this.A0M.A08();
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4615Lu
    public final void AEt(Bundle bundle) {
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4615Lu
    public String getCurrentClientToken() {
        return this.A0G.A11();
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4615Lu
    public final boolean onActivityResult(int i2, int i3, Intent intent) {
        return false;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4615Lu
    public final void onDestroy() {
        this.A0N.A03();
        C36345J c36345j = this.A04;
        if (c36345j != null) {
            c36345j.A0O(this.A0I);
        }
        if (this.A07 != null) {
            AbstractC5510aS abstractC5510aS = this.A0G;
            if (A0a[0].charAt(29) == 'D') {
                throw new RuntimeException();
            }
            A0a[0] = "voPpcOtL9PQSCLq1wYvqOCQr8JaLbGKq";
            if (!TextUtils.isEmpty(abstractC5510aS.A11())) {
                this.A0K.A9J(this.A0G.A11(), new C4704NL().A03(this.A07.getViewabilityChecker()).A02(this.A07.getTouchDataRecorder()).A05());
            }
            this.A07.A0C();
        }
        this.A0M.A07();
        this.A0Y.setToolbarListener(null);
        this.A03 = null;
        this.A04 = null;
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z) {
            ACj(false);
        } else {
            ACJ(false);
        }
    }

    public void setListener(InterfaceC4614Lt interfaceC4614Lt) {
    }

    public void setServerSideRewardHandler(C4837PU c4837pu) {
        this.A08 = c4837pu;
    }
}
