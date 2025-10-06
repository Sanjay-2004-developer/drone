package com.facebook.ads.redexgen.X;

import android.view.View;
import java.util.Arrays;
import okio.Utf8;

/* loaded from: assets/audience_network.dex */
public class OI implements View.OnClickListener {
    public static byte[] A01;
    public final /* synthetic */ C1073Sl A00;

    static {
        A01();
    }

    public static String A00(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A01, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] ^ i4) ^ 2);
        }
        return new String(copyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{41, 50, 50, 49, Utf8.REPLACEMENT_BYTE, 60, 47};
    }

    public OI(C1073Sl c1073Sl) {
        this.A00 = c1073Sl;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        boolean z;
        OL ol;
        if (K0.A02(this)) {
            return;
        }
        try {
            z = this.A00.A0O;
            if (z) {
                return;
            }
            ol = this.A00.A0M;
            ol.A02(A00(0, 7, 95));
        } catch (Throwable th) {
            K0.A00(th, this);
        }
    }
}
