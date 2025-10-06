package com.facebook.ads.redexgen.X;

import android.view.View;
import java.util.Arrays;

/* loaded from: assets/audience_network.dex */
public class MG implements View.OnClickListener {
    public static byte[] A01;
    public final /* synthetic */ TS A00;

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

    public MG(TS ts) {
        this.A00 = ts;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        InterfaceC0899Lt interfaceC0899Lt;
        if (K0.A02(this)) {
            return;
        }
        try {
            interfaceC0899Lt = this.A00.A06;
            interfaceC0899Lt.A3z(A00(0, 15, 9));
        } catch (Throwable th) {
            K0.A00(th, this);
        }
    }
}
