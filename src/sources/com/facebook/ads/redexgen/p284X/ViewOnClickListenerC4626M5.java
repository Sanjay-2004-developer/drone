package com.facebook.ads.redexgen.p284X;

import android.view.View;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.M5 */
/* loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC4626M5 implements View.OnClickListener {
    public static byte[] A01;
    public final /* synthetic */ C5085TU A00;

    static {
        A01();
    }

    public static String A00(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A01, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] - i4) - 61);
        }
        return new String(copyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{43, 41, 27, 40, 25, 34, 31, 25, 33};
    }

    public ViewOnClickListenerC4626M5(C5085TU c5085tu) {
        this.A00 = c5085tu;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            this.A00.A0X(false, A00(0, 9, 121));
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }
}
