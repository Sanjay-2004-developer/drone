package com.facebook.ads.redexgen.p284X;

import android.view.View;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.MG */
/* loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC4637MG implements View.OnClickListener {
    public static byte[] A01;
    public final /* synthetic */ C5083TS A00;

    static {
        A01();
    }

    public static String A00(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A01, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] - i4) - 108);
        }
        return new String(copyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{-27, -38, -25, -37, -28, -25, -30, -72, -23, -42, -72, -31, -34, -40, -32};
    }

    public ViewOnClickListenerC4637MG(C5083TS c5083ts) {
        this.A00 = c5083ts;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        InterfaceC4614Lt interfaceC4614Lt;
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            interfaceC4614Lt = this.A00.A06;
            interfaceC4614Lt.A3z(A00(0, 15, 9));
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }
}
