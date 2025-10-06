package com.bytedance.sdk.openadsdk.p270l;

import com.amazon.device.ads.DTBMetricsConfiguration;
import com.ironsource.network.C7167b;

/* compiled from: NetType.java */
/* renamed from: com.bytedance.sdk.openadsdk.l.d */
/* loaded from: classes2.dex */
public enum EnumC3109d {
    TYPE_2G("2g"),
    TYPE_3G(C7167b.f17125a),
    TYPE_4G("4g"),
    TYPE_5G("5g"),
    TYPE_WIFI(C7167b.f17126b),
    TYPE_MOBILE(DTBMetricsConfiguration.APSMETRICS_LEVEL2_KEY),
    TYPE_UNKNOWN("unknown");


    /* renamed from: h */
    private String f12681h;

    EnumC3109d(String str) {
        this.f12681h = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.f12681h;
    }
}
