package com.facebook.ads.redexgen.p284X;

import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.widget.LinearLayout;

/* renamed from: com.facebook.ads.redexgen.X.PS */
/* loaded from: assets/audience_network.dex */
public final class C4835PS {
    public ViewOnClickListenerC5058T3 A00;
    public final C337919 A01;
    public final C33901K A02;
    public final C33941O A03;
    public final C34031X A04;
    public final C5371YA A05;
    public final C4427In A06;
    public static String[] A07 = {"67PC1vS7qkP", "IjFo3BG6VwtzNtFBLMxB3hm7uxcMitzp", "CicRHWg02u8tYTVNboa", "Lc1HqPOOGgkkm0o4iF185HVfJQb2Oy4J", "rfUiy7qGv2cTTJD", "veTQu7RBhk0w6DuY7Y8JViB1PkIKs", "nFnk8VxBkehLa6QhTm5QccOE2IAl", "l0nPd7gOfqjUiTZVoVDHfvPfOU4VPF8e"};
    public static final int A0A = (int) (C4553Ku.A02 * 4.0f);
    public static final int A08 = (int) (C4553Ku.A02 * 72.0f);
    public static final int A09 = (int) (C4553Ku.A02 * 8.0f);

    public C4835PS(C5371YA c5371ya, InterfaceC4419If interfaceC4419If, AbstractC5510aS abstractC5510aS) {
        this.A05 = c5371ya;
        this.A06 = new C4427In(abstractC5510aS.A11(), interfaceC4419If);
        this.A01 = abstractC5510aS.A0u();
        this.A02 = abstractC5510aS.A0v().A0E();
        this.A04 = abstractC5510aS.A0z();
        this.A03 = abstractC5510aS.A0v().A0G();
    }

    private View A00(ViewOnClickListenerC5058T3 viewOnClickListenerC5058T3) {
        C4733No c4733No = new C4733No(this.A05, this.A01.A01(), true, false, false);
        c4733No.A03(this.A02.A06(), this.A02.A01(), null, false, true);
        c4733No.setAlignment(17);
        C4727Ni c4727Ni = new C4727Ni(this.A05);
        C4590LV.A0M(c4727Ni, 0);
        c4727Ni.setRadius(50);
        new AsyncTaskC5063T8(c4727Ni, this.A05).A04().A07(this.A04.A01());
        LinearLayout linearLayout = new LinearLayout(this.A05);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        int i2 = A08;
        linearLayout.addView(c4727Ni, new LinearLayout.LayoutParams(i2, i2));
        LinearLayout.LayoutParams imageParams = new LinearLayout.LayoutParams(-2, -2);
        int i3 = A09;
        imageParams.setMargins(0, i3, 0, i3);
        linearLayout.addView(c4733No, imageParams);
        if (viewOnClickListenerC5058T3 != null) {
            C4590LV.A0J(viewOnClickListenerC5058T3);
            linearLayout.addView(viewOnClickListenerC5058T3, imageParams);
            if (TextUtils.isEmpty(viewOnClickListenerC5058T3.getText())) {
                C4590LV.A0H(viewOnClickListenerC5058T3);
            }
        }
        return linearLayout;
    }

    private C4149ED A01() {
        C4149ED c4149ed = new C4149ED(this.A05);
        c4149ed.setLayoutManager(new C5434ZC(this.A05, 0, false));
        c4149ed.setAdapter(new C4975Ri(this.A05, this.A03.A01(), A0A, this.A00));
        return c4149ed;
    }

    private final EnumC4834PR A02() {
        if (!this.A03.A01().isEmpty()) {
            return EnumC4834PR.A04;
        }
        EnumC4834PR enumC4834PR = EnumC4834PR.A03;
        String[] strArr = A07;
        if (strArr[3].charAt(8) == strArr[7].charAt(8)) {
            throw new RuntimeException();
        }
        A07[4] = "qwlEjiYhEcV8j1J";
        return enumC4834PR;
    }

    public final Pair<EnumC4834PR, View> A03(ViewOnClickListenerC5058T3 viewOnClickListenerC5058T3) {
        View A01;
        this.A00 = viewOnClickListenerC5058T3;
        EnumC4834PR A02 = A02();
        switch (C4833PQ.A00[A02.ordinal()]) {
            case 1:
                A01 = A01();
                break;
            default:
                ViewOnClickListenerC5058T3 viewOnClickListenerC5058T32 = this.A00;
                if (A07[4].length() == 15) {
                    String[] strArr = A07;
                    strArr[3] = "Oe6IO8Uak3tx5GvHWoKp5mKUb4E2rtDt";
                    strArr[7] = "t7tx5cDm578ghKblxCWBuUm65hKnqcQl";
                    A01 = A00(viewOnClickListenerC5058T32);
                    break;
                } else {
                    throw new RuntimeException();
                }
        }
        C4429Ip.A04(A01, this.A06, EnumC4426Im.A0S);
        return new Pair<>(A02, A01);
    }
}
