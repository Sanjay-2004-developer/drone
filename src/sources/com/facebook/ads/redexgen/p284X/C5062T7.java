package com.facebook.ads.redexgen.p284X;

import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import java.text.NumberFormat;
import java.util.Arrays;
import java.util.HashMap;

/* renamed from: com.facebook.ads.redexgen.X.T7 */
/* loaded from: assets/audience_network.dex */
public final class C5062T7 extends C34602S {
    public static byte[] A07;
    public static final int A08;
    public static final int A09;
    public static final int A0A;
    public static final int A0B;
    public static final int A0C;
    public final LinearLayout A00;
    public final RelativeLayout A01;
    public final AbstractC5510aS A02;
    public final C5371YA A03;
    public final InterfaceC4419If A04;
    public final C4582LN A05;
    public final InterfaceC4614Lt A06;

    public static String A03(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A07, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] - i4) - 50);
        }
        return new String(copyOfRange);
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 20 out of bounds for length 17
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.restartVar(DebugInfoParser.java:193)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:141)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:636)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    private void A05() {
        RelativeLayout relativeLayout = new RelativeLayout(this.A03);
        C4727Ni c4727Ni = new C4727Ni(this.A03);
        AsyncTaskC5063T8 asyncTaskC5063T8 = new AsyncTaskC5063T8(c4727Ni, this.A03);
        int i2 = A0C;
        asyncTaskC5063T8.A05(i2, i2).A07(this.A02.A0z().A01());
        c4727Ni.setFullCircleCorners(true);
        C4590LV.A0M(c4727Ni, 0);
        C4590LV.A0K(c4727Ni);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i2, i2);
        int i3 = A0B;
        layoutParams.setMargins(i3, i3, i3, i3);
        layoutParams.addRule(14);
        relativeLayout.addView(c4727Ni, layoutParams);
        TextView textView = new TextView(this.A03);
        C4590LV.A0K(textView);
        textView.setTextColor(this.A02.A0u().A01().A06(true));
        textView.setText(this.A02.A0v().A0E().A06());
        textView.setGravity(17);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams2.addRule(14);
        layoutParams2.addRule(3, c4727Ni.getId());
        relativeLayout.addView(textView, layoutParams2);
        LinearLayout linearLayout = new LinearLayout(this.A03);
        C4590LV.A0K(linearLayout);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams3.setMargins(i3, 0, i3, i3);
        layoutParams3.addRule(14);
        layoutParams3.addRule(3, textView.getId());
        relativeLayout.addView(linearLayout, layoutParams3);
        C4729Nk c4729Nk = new C4729Nk(this.A03, A0A, 5, A09, -1);
        c4729Nk.setGravity(16);
        linearLayout.addView(c4729Nk, new LinearLayout.LayoutParams(-2, -1));
        TextView textView2 = new TextView(this.A03);
        textView2.setTextColor(this.A02.A0u().A01().A06(true));
        textView2.setGravity(16);
        textView2.setIncludeFontPadding(false);
        C4590LV.A0X(textView2, false, 14);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -1);
        layoutParams4.leftMargin = A08;
        linearLayout.addView(textView2, layoutParams4);
        if (TextUtils.isEmpty(this.A02.A0v().A0E().A03())) {
            linearLayout.setVisibility(8);
        } else {
            linearLayout.setVisibility(0);
            c4729Nk.setRating(Float.parseFloat(this.A02.A0v().A0E().A03()));
            if (this.A02.A0v().A0E().A02() != null) {
                textView2.setText(A03(0, 1, 20) + NumberFormat.getNumberInstance().format(Integer.parseInt(this.A02.A0v().A0E().A02())) + A03(1, 1, 41));
            }
        }
        TextView textView3 = new TextView(this.A03);
        textView3.setTextColor(this.A02.A0u().A01().A06(true));
        textView3.setText(this.A02.A0v().A0E().A01());
        textView3.setGravity(17);
        textView3.setPadding(i3, i3, i3, i3);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams5.addRule(14);
        layoutParams5.addRule(3, linearLayout.getId());
        relativeLayout.addView(textView3, layoutParams5);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-1, -1);
        layoutParams6.gravity = 4;
        layoutParams6.weight = 0.8f;
        this.A00.addView(relativeLayout, layoutParams6);
    }

    public static void A06() {
        A07 = new byte[]{110, -124};
    }

    static {
        A06();
        A0B = (int) (C34602S.A08 * 12.0f);
        A0C = (int) (C34602S.A08 * 84.0f);
        A0A = (int) (C34602S.A08 * 14.0f);
        A08 = (int) (C34602S.A08 * 8.0f);
        A09 = C34712d.A01(-1, 77);
    }

    public C5062T7(C5371YA c5371ya, AbstractC5510aS abstractC5510aS, InterfaceC4419If interfaceC4419If, InterfaceC4614Lt interfaceC4614Lt) {
        super(c5371ya);
        C4582LN c4582ln = new C4582LN();
        this.A05 = c4582ln;
        this.A03 = c5371ya;
        this.A02 = abstractC5510aS;
        this.A04 = interfaceC4419If;
        this.A06 = interfaceC4614Lt;
        c4582ln.A05();
        setRadius(20.0f);
        setMaxCardElevation(75.0f);
        RelativeLayout relativeLayout = new RelativeLayout(c5371ya);
        this.A01 = relativeLayout;
        C4734Np.A00(c5371ya, relativeLayout, abstractC5510aS.A0v().A0D().A07());
        LinearLayout linearLayout = new LinearLayout(c5371ya);
        this.A00 = linearLayout;
        linearLayout.setOrientation(1);
        A05();
        A04();
        relativeLayout.addView(linearLayout, new RelativeLayout.LayoutParams(-1, -1));
        addView(relativeLayout, new FrameLayout.LayoutParams(-1, -1));
    }

    private void A04() {
        ViewOnClickListenerC5058T3 viewOnClickListenerC5058T3 = new ViewOnClickListenerC5058T3(this.A03, EnumC4855Pm.A04.A02(), this.A02.A0u().A01(), this.A02.A0v().A0F().A06(), this.A04, this.A06, null, this.A05, this.A02.A0x());
        viewOnClickListenerC5058T3.setViewShowsOverMedia(true);
        C4590LV.A0G(1001, viewOnClickListenerC5058T3);
        viewOnClickListenerC5058T3.setCta(this.A02.A0v().A0F(), this.A02.A11(), new HashMap(), null);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        int i2 = A0B;
        viewOnClickListenerC5058T3.setPadding(i2, i2, i2, i2);
        layoutParams.setMargins(i2, i2, i2, i2 * 2);
        this.A00.addView(viewOnClickListenerC5058T3, layoutParams);
    }
}
