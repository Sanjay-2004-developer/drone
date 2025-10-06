package com.bytedance.sdk.openadsdk.core.model;

import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import org.json.JSONObject;

/* compiled from: DeepLink.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.model.j */
/* loaded from: classes2.dex */
public class C2937j {

    /* renamed from: a */
    private String f11289a;

    /* renamed from: b */
    private String f11290b;

    /* renamed from: c */
    private int f11291c;

    /* renamed from: a */
    public String m16086a() {
        return this.f11289a;
    }

    /* renamed from: a */
    public void m16088a(String str) {
        this.f11289a = str;
    }

    /* renamed from: b */
    public String m16089b() {
        return this.f11290b;
    }

    /* renamed from: b */
    public void m16090b(String str) {
        this.f11290b = str;
    }

    /* renamed from: c */
    public int m16091c() {
        return this.f11291c;
    }

    /* renamed from: a */
    public void m16087a(int i2) {
        this.f11291c = i2;
    }

    /* renamed from: d */
    public JSONObject m16092d() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(ApsMetricsDataMap.APSMETRICS_FIELD_URL, this.f11289a);
            jSONObject.put("ft", this.f11291c);
            jSONObject.put("fu", this.f11290b);
            return jSONObject;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }
}
