package com.bytedance.sdk.openadsdk.l;

import com.amazon.device.ads.DTBMetricsConfiguration;

/* compiled from: NetType.java */
/* loaded from: classes2.dex */
public enum d {
    TYPE_2G("2g"),
    TYPE_3G(com.ironsource.network.b.f10809a),
    TYPE_4G("4g"),
    TYPE_5G("5g"),
    TYPE_WIFI(com.ironsource.network.b.f10810b),
    TYPE_MOBILE(DTBMetricsConfiguration.APSMETRICS_LEVEL2_KEY),
    TYPE_UNKNOWN("unknown");


    /* renamed from: h, reason: collision with root package name */
    private String f7402h;

    d(String str) {
        this.f7402h = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.f7402h;
    }
}
