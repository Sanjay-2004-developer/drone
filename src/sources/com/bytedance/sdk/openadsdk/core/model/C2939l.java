package com.bytedance.sdk.openadsdk.core.model;

import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: DspStyle.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.model.l */
/* loaded from: classes2.dex */
public class C2939l {

    /* renamed from: a */
    private final int f11293a;

    /* renamed from: b */
    private final int f11294b;

    /* renamed from: c */
    private final int f11295c;

    /* renamed from: d */
    private final int f11296d;

    public C2939l(JSONObject jSONObject) {
        this.f11293a = jSONObject.optInt("auto_click", 0);
        this.f11294b = jSONObject.optInt("close_jump_probability", 0);
        this.f11295c = jSONObject.optInt("skip_jump_probability", 0);
        this.f11296d = jSONObject.optInt("hidden_bar", 0);
    }

    /* renamed from: a */
    public int m16096a() {
        return this.f11293a;
    }

    /* renamed from: b */
    public int m16097b() {
        int i2 = this.f11294b;
        if (i2 < 0 || i2 > 100) {
            return 0;
        }
        return i2;
    }

    /* renamed from: c */
    public int m16098c() {
        int i2 = this.f11295c;
        if (i2 < 0 || i2 > 100) {
            return 0;
        }
        return i2;
    }

    /* renamed from: d */
    public boolean m16099d() {
        return this.f11296d == 1;
    }

    /* renamed from: e */
    public JSONObject m16100e() {
        try {
            JSONObject jSONObject = new JSONObject();
            int i2 = this.f11293a;
            if (i2 == 1) {
                jSONObject.put("auto_click", i2);
            }
            int i3 = this.f11294b;
            if (i3 > 0 && i3 <= 100) {
                jSONObject.put("close_jump_probability", i3);
            }
            int i4 = this.f11295c;
            if (i4 > 0 && i4 <= 100) {
                jSONObject.put("skip_jump_probability", i4);
            }
            if (this.f11296d == 1) {
                jSONObject.put("hidden_bar", 1);
            }
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static boolean m16095a(AbstractC2944q abstractC2944q) {
        if (abstractC2944q == null || !abstractC2944q.mo16320at() || abstractC2944q.mo16282aH() == null) {
            return false;
        }
        return abstractC2944q.mo16282aH().m16099d();
    }
}
