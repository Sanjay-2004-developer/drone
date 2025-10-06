package com.facebook.ads.redexgen.p284X;

import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.Mu */
/* loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC4677Mu implements View.OnClickListener {
    public static byte[] A02;
    public final /* synthetic */ C5371YA A00;
    public final /* synthetic */ C4679Mw A01;

    static {
        A01();
    }

    public static String A00(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A02, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] - i4) - 66);
        }
        return new String(copyOfRange);
    }

    public static void A01() {
        A02 = new byte[]{-58, -57, -44, -38, -39, -97, -57, -47, -58, -45, -48, 20, 33, 18, 20, 22, 39, 28, 41, 28, 39, 44, -60, -47, -57, -43, -46, -52, -57, -111, -52, -47, -41, -56, -47, -41, -111, -60, -58, -41, -52, -46, -47, -111, -71, -84, -88, -70};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String str;
        String str2;
        String str3;
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            str = this.A01.A06;
            if (TextUtils.isEmpty(str)) {
                return;
            }
            String A00 = A00(0, 11, 35);
            str2 = this.A01.A06;
            if (A00.equals(str2)) {
                return;
            }
            String A002 = A00(22, 26, 33);
            str3 = this.A01.A06;
            Intent intent = new Intent(A002, C4535Kc.A00(str3));
            intent.addFlags(268435456);
            this.A00.A0E().A8W();
            try {
                C4522KN.A0B(this.A00, intent);
            } catch (C4520KL e2) {
                Throwable cause = e2.getCause();
                Throwable th = e2;
                if (cause != null) {
                    th = e2.getCause();
                }
                this.A00.A07().A9M(A00(11, 11, 113), C37847x.A00, new C37857y(th));
            }
        } catch (Throwable th2) {
            C4499K0.A00(th2, this);
        }
    }

    public ViewOnClickListenerC4677Mu(C4679Mw c4679Mw, C5371YA c5371ya) {
        this.A01 = c4679Mw;
        this.A00 = c5371ya;
    }
}
