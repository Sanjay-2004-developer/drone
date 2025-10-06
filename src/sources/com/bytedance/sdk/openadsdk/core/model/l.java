package com.bytedance.sdk.openadsdk.core.model;

import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: DspStyle.java */
/* loaded from: classes2.dex */
public class l {

    /* renamed from: a, reason: collision with root package name */
    private final int f6332a;

    /* renamed from: b, reason: collision with root package name */
    private final int f6333b;

    /* renamed from: c, reason: collision with root package name */
    private final int f6334c;

    /* renamed from: d, reason: collision with root package name */
    private final int f6335d;

    public l(JSONObject jSONObject) {
        this.f6332a = jSONObject.optInt("auto_click", 0);
        this.f6333b = jSONObject.optInt("close_jump_probability", 0);
        this.f6334c = jSONObject.optInt("skip_jump_probability", 0);
        this.f6335d = jSONObject.optInt("hidden_bar", 0);
    }

    public int a() {
        return this.f6332a;
    }

    public int b() {
        int i2 = this.f6333b;
        if (i2 < 0 || i2 > 100) {
            return 0;
        }
        return i2;
    }

    public int c() {
        int i2 = this.f6334c;
        if (i2 < 0 || i2 > 100) {
            return 0;
        }
        return i2;
    }

    public boolean d() {
        return this.f6335d == 1;
    }

    public JSONObject e() {
        try {
            JSONObject jSONObject = new JSONObject();
            int i2 = this.f6332a;
            if (i2 == 1) {
                jSONObject.put("auto_click", i2);
            }
            int i3 = this.f6333b;
            if (i3 > 0 && i3 <= 100) {
                jSONObject.put("close_jump_probability", i3);
            }
            int i4 = this.f6334c;
            if (i4 > 0 && i4 <= 100) {
                jSONObject.put("skip_jump_probability", i4);
            }
            if (this.f6335d == 1) {
                jSONObject.put("hidden_bar", 1);
            }
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }

    public static boolean a(q qVar) {
        if (qVar == null || !qVar.at() || qVar.aH() == null) {
            return false;
        }
        return qVar.aH().d();
    }
}
