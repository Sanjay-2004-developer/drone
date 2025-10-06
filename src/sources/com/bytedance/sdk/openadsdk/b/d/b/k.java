package com.bytedance.sdk.openadsdk.b.d.b;

import org.json.JSONObject;

/* compiled from: LoadVideoStartModel.java */
/* loaded from: classes2.dex */
public class k implements c {

    /* renamed from: a, reason: collision with root package name */
    private final String f4801a;

    /* renamed from: b, reason: collision with root package name */
    private final long f4802b;

    public k(String str, long j2) {
        this.f4801a = str;
        this.f4802b = j2;
    }

    @Override // com.bytedance.sdk.openadsdk.b.d.b.c
    public void a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("preload_url", this.f4801a);
            jSONObject.put("preload_size", this.f4802b);
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.l.e("LoadVideoStartModel", th.getMessage());
        }
    }
}
