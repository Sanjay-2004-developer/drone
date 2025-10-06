package com.facebook.ads.redexgen.p284X;

import android.os.Build;
import android.view.View;

/* renamed from: com.facebook.ads.redexgen.X.Qd */
/* loaded from: assets/audience_network.dex */
public final class C4908Qd {
    public static boolean A00(View view) {
        return view.getBackground() == null || (Build.VERSION.SDK_INT >= 19 && view.getBackground().getAlpha() <= 0);
    }
}
