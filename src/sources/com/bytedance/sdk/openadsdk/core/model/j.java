package com.bytedance.sdk.openadsdk.core.model;

import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import org.json.JSONObject;

/* compiled from: DeepLink.java */
/* loaded from: classes2.dex */
public class j {

    /* renamed from: a, reason: collision with root package name */
    private String f6328a;

    /* renamed from: b, reason: collision with root package name */
    private String f6329b;

    /* renamed from: c, reason: collision with root package name */
    private int f6330c;

    public String a() {
        return this.f6328a;
    }

    public void a(String str) {
        this.f6328a = str;
    }

    public String b() {
        return this.f6329b;
    }

    public void b(String str) {
        this.f6329b = str;
    }

    public int c() {
        return this.f6330c;
    }

    public void a(int i2) {
        this.f6330c = i2;
    }

    public JSONObject d() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(ApsMetricsDataMap.APSMETRICS_FIELD_URL, this.f6328a);
            jSONObject.put("ft", this.f6330c);
            jSONObject.put("fu", this.f6329b);
            return jSONObject;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }
}
