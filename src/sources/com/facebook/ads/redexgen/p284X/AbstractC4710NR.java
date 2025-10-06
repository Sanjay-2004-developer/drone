package com.facebook.ads.redexgen.p284X;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import java.util.Arrays;
import java.util.HashMap;

/* renamed from: com.facebook.ads.redexgen.X.NR */
/* loaded from: assets/audience_network.dex */
public abstract class AbstractC4710NR extends LinearLayout {
    public static byte[] A06;
    public static String[] A07 = {"cmzsI0MqV", "rmZj6bXGr2Mc3k6GGfUNTI8ab", "Oqa2BQOYUIgPEQnUKqUaSgjmS1hAy2aw", "VbR8t651F3u5xAC0yd", "KwIIB1PdAD0xOvkamO3Meu", "6KEr", "QBka00Gf2XeExLF7IYa6e3", ""};
    public static final LinearLayout.LayoutParams A08;
    public final int A00;
    public final View.OnClickListener A01;
    public final RelativeLayout A02;
    public final C5371YA A03;
    public final ViewOnClickListenerC5058T3 A04;
    public final C4727Ni A05;

    public static String A00(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A06, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] - i4) - 49);
        }
        return new String(copyOfRange);
    }

    public static void A01() {
        byte[] bArr = {9, 12, 12, 13, 28, 9, 17, 20, 27};
        if (A07[1].length() != 25) {
            throw new RuntimeException();
        }
        A07[2] = "W8PIFEgMaUlhByfzvyeLgAFdtcDk8ZOz";
        A06 = bArr;
    }

    public abstract void A0C(int i2);

    static {
        A01();
        A08 = new LinearLayout.LayoutParams(-2, -2);
    }

    public AbstractC4710NR(C5371YA c5371ya, int i2, C33921M c33921m, boolean z, String str, InterfaceC4419If interfaceC4419If, InterfaceC4614Lt interfaceC4614Lt, C4906Qb c4906Qb, C4582LN c4582ln, C33971R c33971r) {
        super(c5371ya);
        C4590LV.A0K(this);
        this.A03 = c5371ya;
        this.A00 = i2;
        C4727Ni c4727Ni = new C4727Ni(c5371ya);
        this.A05 = c4727Ni;
        C4590LV.A0M(c4727Ni, 0);
        C4590LV.A0K(c4727Ni);
        ViewOnClickListenerC5058T3 viewOnClickListenerC5058T3 = new ViewOnClickListenerC5058T3(c5371ya, str, c33921m, z, interfaceC4419If, interfaceC4614Lt, c4906Qb, c4582ln, c33971r);
        this.A04 = viewOnClickListenerC5058T3;
        C4590LV.A0G(1001, viewOnClickListenerC5058T3);
        this.A01 = C4738Nt.A03(viewOnClickListenerC5058T3, A00(0, 9, 119));
        RelativeLayout relativeLayout = new RelativeLayout(c5371ya);
        this.A02 = relativeLayout;
        relativeLayout.setLayoutParams(A08);
        C4590LV.A0K(relativeLayout);
    }

    public void A09() {
    }

    public void A0A() {
    }

    public void A0B() {
        this.A05.setOnClickListener(this.A01);
    }

    public final ViewOnClickListenerC5058T3 getCTAButton() {
        return this.A04;
    }

    public View getExpandableLayout() {
        return null;
    }

    public final ImageView getIconView() {
        return this.A05;
    }

    public void setInfo(C33901K c33901k, C33931N c33931n, String str, String str2, InterfaceC4714NV interfaceC4714NV) {
        this.A04.setCta(c33931n, str, new HashMap(), interfaceC4714NV);
        AsyncTaskC5063T8 asyncTaskC5063T8 = new AsyncTaskC5063T8(this.A05, this.A03);
        int i2 = this.A00;
        asyncTaskC5063T8.A05(i2, i2).A07(str2);
    }

    public void setTitleMaxLines(int i2) {
    }
}
