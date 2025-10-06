package com.bytedance.sdk.openadsdk.b.d.b;

import org.json.JSONObject;

/* compiled from: EndcardSkipModel.java */
/* loaded from: classes2.dex */
public class b implements c {

    /* renamed from: a, reason: collision with root package name */
    private long f4775a;

    /* renamed from: b, reason: collision with root package name */
    private long f4776b;

    /* renamed from: c, reason: collision with root package name */
    private int f4777c;

    /* renamed from: d, reason: collision with root package name */
    private int f4778d;

    public void a(long j2) {
        this.f4775a = j2;
    }

    public void b(long j2) {
        this.f4776b = j2;
    }

    public void a(int i2) {
        this.f4777c = i2;
    }

    public void b(int i2) {
        this.f4778d = i2;
    }

    @Override // com.bytedance.sdk.openadsdk.b.d.b.c
    public void a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("buffers_time", this.f4775a);
            jSONObject.put("total_duration", this.f4776b);
            jSONObject.put("vbtt_skip_type", this.f4777c);
            jSONObject.put("skip_reason", this.f4778d);
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.l.e("EndcardSkipModel", th.getMessage());
        }
    }
}
