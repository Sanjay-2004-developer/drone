package com.bytedance.sdk.openadsdk.b.d.b;

import org.json.JSONObject;

/* compiled from: PlayBufferModel.java */
/* loaded from: classes2.dex */
public class m implements c {

    /* renamed from: a, reason: collision with root package name */
    public long f4807a;

    /* renamed from: b, reason: collision with root package name */
    public int f4808b;

    /* renamed from: c, reason: collision with root package name */
    public long f4809c;

    public void a(long j2) {
        this.f4807a = j2;
    }

    public void a(int i2) {
        this.f4808b = i2;
    }

    public void b(long j2) {
        this.f4809c = j2;
    }

    @Override // com.bytedance.sdk.openadsdk.b.d.b.c
    public void a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("buffers_time", this.f4807a);
            jSONObject.put("buffers_count", this.f4808b);
            jSONObject.put("total_duration", this.f4809c);
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.l.e("PlayBufferModel", th.getMessage());
        }
    }
}
