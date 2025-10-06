package com.facebook.ads.redexgen.p284X;

import android.os.Handler;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;

/* renamed from: com.facebook.ads.redexgen.X.Eg */
/* loaded from: assets/audience_network.dex */
public final class C4178Eg extends AbstractC5108Ts<C5484a2> {
    public static String[] A00 = {"ByMq6MLqhjUJsdWB3RBIp", "zuOr3", "msyHKBX3wHVeYE5obxbctQprcgEzI02t", "I3sOgeRwcNYGF4oixOV5Q17", "dcB", "ibtCqc8qysdz0E5AMIDmPhuL1XZA", "mNtKCg4kzaH6sXUtb2oDuqx2", "ObFvkEusatMYzjWaq72f4FkWXHrQjerH"};

    public C4178Eg(C5484a2 c5484a2) {
        super(c5484a2);
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractRunnableC4507K8
    public final void A06() {
        C5371YA c5371ya;
        Handler handler;
        Runnable runnable;
        C5484a2 A07 = A07();
        if (A07 == null) {
            return;
        }
        c5371ya = A07.A08;
        String[] strArr = A00;
        if (strArr[3].length() == strArr[4].length()) {
            throw new RuntimeException();
        }
        A00[5] = "SiVLKh";
        if (C4607Lm.A02(c5371ya)) {
            A07.A07();
            return;
        }
        handler = A07.A05;
        runnable = A07.A0C;
        handler.postDelayed(runnable, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
    }
}
