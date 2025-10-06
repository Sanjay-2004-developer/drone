package com.bytedance.sdk.openadsdk.b.d.b;

import org.json.JSONObject;

/* compiled from: LoadVideoErrorModel.java */
/* loaded from: classes2.dex */
public class j implements c {

    /* renamed from: a, reason: collision with root package name */
    private String f4795a;

    /* renamed from: b, reason: collision with root package name */
    private long f4796b;

    /* renamed from: c, reason: collision with root package name */
    private long f4797c;

    /* renamed from: d, reason: collision with root package name */
    private int f4798d;

    /* renamed from: e, reason: collision with root package name */
    private String f4799e;

    /* renamed from: f, reason: collision with root package name */
    private String f4800f;

    public void a(String str) {
        this.f4795a = str;
    }

    public void a(long j2) {
        this.f4796b = j2;
    }

    public void b(long j2) {
        this.f4797c = j2;
    }

    public void a(int i2) {
        this.f4798d = i2;
    }

    public void b(String str) {
        this.f4799e = str;
    }

    public void c(String str) {
        this.f4800f = str;
    }

    @Override // com.bytedance.sdk.openadsdk.b.d.b.c
    public void a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("preload_url", this.f4795a);
            jSONObject.put("preload_size", this.f4796b);
            jSONObject.put("load_time", this.f4797c);
            jSONObject.put("error_code", this.f4798d);
            jSONObject.put("error_message", this.f4799e);
            jSONObject.put("error_message_server", this.f4800f);
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.l.e("LoadVideoErrorModel", th.getMessage());
        }
    }
}
