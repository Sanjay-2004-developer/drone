package com.facebook.ads.redexgen.p284X;

import android.view.View;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.PT */
/* loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC4836PT implements View.OnClickListener {
    public static byte[] A01;
    public final /* synthetic */ C4975Ri A00;

    static {
        A01();
    }

    public static String A00(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A01, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] - i4) - 111);
        }
        return new String(copyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{21, 30, 20, 19, 17, 34, 20, 35};
    }

    public ViewOnClickListenerC4836PT(C4975Ri c4975Ri) {
        this.A00 = c4975Ri;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewOnClickListenerC5058T3 viewOnClickListenerC5058T3;
        ViewOnClickListenerC5058T3 viewOnClickListenerC5058T32;
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            viewOnClickListenerC5058T3 = this.A00.A02;
            if (viewOnClickListenerC5058T3 == null) {
                return;
            }
            viewOnClickListenerC5058T32 = this.A00.A02;
            viewOnClickListenerC5058T32.A09(A00(0, 8, 65));
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }
}
