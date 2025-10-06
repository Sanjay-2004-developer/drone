package com.bytedance.sdk.openadsdk.utils;

import android.content.Context;
import com.amazon.device.ads.DTBMetricsConfiguration;
import com.bytedance.sdk.component.utils.C2538v;
import com.ironsource.network.C7167b;

/* compiled from: PAGNetworkTools.java */
/* renamed from: com.bytedance.sdk.openadsdk.utils.q */
/* loaded from: classes2.dex */
public class C3182q {
    /* renamed from: a */
    public static String m18450a(Context context) {
        int m13548a = C2538v.m13548a(context, 0L);
        return m13548a != 2 ? m13548a != 3 ? m13548a != 4 ? m13548a != 5 ? m13548a != 6 ? DTBMetricsConfiguration.APSMETRICS_LEVEL2_KEY : "5g" : "4g" : C7167b.f17126b : C7167b.f17125a : "2g";
    }
}
