package com.facebook.ads.redexgen.p284X;

import android.view.View;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.OH */
/* loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC4762OH implements View.OnClickListener {
    public static byte[] A01;
    public final /* synthetic */ C5040Sl A00;

    static {
        A01();
    }

    public static String A00(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A01, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] ^ i4) ^ 57);
        }
        return new String(copyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{71, 66, 66, 67, 82, 71, 79, 74, 85};
    }

    public ViewOnClickListenerC4762OH(C5040Sl c5040Sl) {
        this.A00 = c5040Sl;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        boolean z;
        C4766OL c4766ol;
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            z = this.A00.A0O;
            if (z) {
                return;
            }
            c4766ol = this.A00.A0M;
            c4766ol.A02(A00(0, 9, 31));
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }
}
