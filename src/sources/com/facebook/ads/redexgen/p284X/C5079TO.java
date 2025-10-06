package com.facebook.ads.redexgen.p284X;

import android.os.Build;
import android.transition.ChangeBounds;
import android.transition.Explode;
import android.transition.TransitionSet;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;

/* renamed from: com.facebook.ads.redexgen.X.TO */
/* loaded from: assets/audience_network.dex */
public final class C5079TO extends AbstractC4648MR {
    public static final int A03 = (int) (C4553Ku.A02 * 8.0f);
    public final RelativeLayout A00;
    public final C34482G A01;
    public final C5371YA A02;

    public C5079TO(C5371YA c5371ya, InterfaceC4419If interfaceC4419If, String str, C34031X c34031x, InterfaceC4615Lu interfaceC4615Lu, InterfaceC4614Lt interfaceC4614Lt) {
        super(c5371ya, interfaceC4419If, str, c34031x, interfaceC4615Lu, interfaceC4614Lt);
        this.A02 = c5371ya;
        this.A01 = C34492H.A00(c5371ya.A01());
        RelativeLayout relativeLayout = new RelativeLayout(getContext());
        this.A00 = relativeLayout;
        addView(relativeLayout, new RelativeLayout.LayoutParams(-1, -1));
        C4590LV.A0M(relativeLayout, -1728053248);
        relativeLayout.setOnClickListener(new ViewOnClickListenerC4653MW(this));
    }

    public static RelativeLayout.LayoutParams A0B(boolean z) {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, z ? -1 : -2);
        layoutParams.addRule(12);
        return layoutParams;
    }

    private void A0C() {
        if (Build.VERSION.SDK_INT >= 21) {
            TransitionSet transitionSet = new TransitionSet();
            transitionSet.setOrdering(0);
            transitionSet.addTransition(new ChangeBounds()).addTransition(new Explode());
            C4590LV.A0V(this, transitionSet);
            return;
        }
        C4590LV.A0T(this);
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC4648MR
    public final void A0L() {
        C34522K A0A = this.A01.A0A();
        C4663Mg c4663Mg = new C4663Mg(this.A02);
        c4663Mg.setInfo(EnumC4598Ld.HIDE_AD, this.A01.A0H(), this.A01.A0G());
        c4663Mg.setOnClickListener(new ViewOnClickListenerC4654MX(this));
        C34522K A0B = this.A01.A0B();
        C4663Mg c4663Mg2 = new C4663Mg(this.A02);
        c4663Mg2.setInfo(EnumC4598Ld.REPORT_AD, this.A01.A0L(), this.A01.A0K());
        c4663Mg2.setOnClickListener(new ViewOnClickListenerC4655MY(this));
        C4663Mg c4663Mg3 = new C4663Mg(this.A02);
        c4663Mg3.setInfo(EnumC4598Ld.AD_CHOICES_ICON, this.A01.A0M(), "");
        c4663Mg3.setOnClickListener(new ViewOnClickListenerC4656MZ(this));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setClickable(true);
        linearLayout.setOrientation(1);
        int i2 = A03;
        linearLayout.setPadding(i2 * 2, i2, i2 * 2, i2);
        C4590LV.A0M(linearLayout, -1);
        if (!A0A.A05().isEmpty()) {
            linearLayout.addView(c4663Mg, layoutParams);
        }
        if (!A0B.A05().isEmpty()) {
            linearLayout.addView(c4663Mg2, layoutParams);
        }
        linearLayout.addView(c4663Mg3, layoutParams);
        A0C();
        this.A00.removeAllViews();
        this.A00.addView(linearLayout, A0B(false));
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC4648MR
    public final void A0M() {
        C4590LV.A0I(this);
        this.A00.removeAllViews();
        C4590LV.A0J(this);
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC4648MR
    public final void A0N(C34522K c34522k, EnumC34502I enumC34502I) {
        String A0E;
        int i2;
        if (enumC34502I == EnumC34502I.A04) {
            return;
        }
        boolean z = enumC34502I == EnumC34502I.A05;
        C4646MP c4646mp = new C4646MP(this.A02, this.A0B);
        if (z) {
            A0E = this.A01.A0F();
        } else {
            A0E = this.A01.A0E();
        }
        C4646MP A0E2 = c4646mp.A0I(A0E).A0H(this.A01.A0D()).A0F(c34522k.A04()).A0E(z ? EnumC4598Ld.REPORT_AD : EnumC4598Ld.HIDE_AD);
        if (z) {
            i2 = -552389;
        } else {
            i2 = -13272859;
        }
        C4647MQ adHiddenView = A0E2.A0D(i2).A0G(this.A0A != null ? this.A0A.A01() : "").A0M();
        C4590LV.A0M(adHiddenView, -1);
        C4590LV.A0T(this);
        this.A00.removeAllViews();
        this.A00.addView(adHiddenView, A0B(true));
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC4648MR
    public final void A0O(C34522K c34522k, EnumC34502I enumC34502I) {
        String A0H;
        boolean z = enumC34502I == EnumC34502I.A05;
        C5371YA c5371ya = this.A02;
        InterfaceC4650MT interfaceC4650MT = this.A0B;
        if (z) {
            A0H = this.A01.A0L();
        } else {
            A0H = this.A01.A0H();
        }
        C4666Mj c4666Mj = new C4666Mj(c5371ya, c34522k, interfaceC4650MT, A0H, z ? EnumC4598Ld.REPORT_AD : EnumC4598Ld.HIDE_AD);
        c4666Mj.setClickable(true);
        C4590LV.A0M(c4666Mj, -1);
        int i2 = A03;
        c4666Mj.setPadding(i2 * 2, i2, i2 * 2, i2);
        A0C();
        this.A00.removeAllViews();
        this.A00.addView(c4666Mj, A0B(false));
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC4648MR
    public final boolean A0P() {
        return false;
    }
}
