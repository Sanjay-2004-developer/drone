package com.bytedance.sdk.openadsdk.b.d.b;

import org.json.JSONObject;

/* compiled from: LoadVideoSuccessModel.java */
/* loaded from: classes2.dex */
public class l implements c {

    /* renamed from: a, reason: collision with root package name */
    private String f4803a;

    /* renamed from: b, reason: collision with root package name */
    private long f4804b;

    /* renamed from: c, reason: collision with root package name */
    private long f4805c;

    /* renamed from: d, reason: collision with root package name */
    private long f4806d;

    public void a(String str) {
        this.f4803a = str;
    }

    public void a(long j2) {
        this.f4804b = j2;
    }

    public void b(long j2) {
        this.f4805c = j2;
    }

    public void c(long j2) {
        this.f4806d = j2;
    }

    @Override // com.bytedance.sdk.openadsdk.b.d.b.c
    public void a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("preload_url", this.f4803a);
            jSONObject.put("preload_size", this.f4804b);
            jSONObject.put("load_time", this.f4805c);
            jSONObject.put("local_cache", this.f4806d);
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.l.e("LoadVideoSuccessModel", th.getMessage());
        }
    }
}
