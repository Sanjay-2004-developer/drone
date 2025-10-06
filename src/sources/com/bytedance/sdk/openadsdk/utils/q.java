package com.bytedance.sdk.openadsdk.utils;

import android.content.Context;
import com.amazon.device.ads.DTBMetricsConfiguration;

/* compiled from: PAGNetworkTools.java */
/* loaded from: classes2.dex */
public class q {
    public static String a(Context context) {
        int a2 = com.bytedance.sdk.component.utils.v.a(context, 0L);
        return a2 != 2 ? a2 != 3 ? a2 != 4 ? a2 != 5 ? a2 != 6 ? DTBMetricsConfiguration.APSMETRICS_LEVEL2_KEY : "5g" : "4g" : com.ironsource.network.b.f10810b : com.ironsource.network.b.f10809a : "2g";
    }
}
