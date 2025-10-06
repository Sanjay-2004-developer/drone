package com.bytedance.sdk.openadsdk.b.d.b;

import org.json.JSONObject;

/* compiled from: FeedBreakModel.java */
/* loaded from: classes2.dex */
public class d implements c {

    /* renamed from: a, reason: collision with root package name */
    public long f4779a;

    /* renamed from: b, reason: collision with root package name */
    public long f4780b;

    /* renamed from: c, reason: collision with root package name */
    public int f4781c;

    /* renamed from: d, reason: collision with root package name */
    public int f4782d = 0;

    public void a(long j2) {
        this.f4779a = j2;
    }

    public void b(long j2) {
        this.f4780b = j2;
    }

    public void a(int i2) {
        this.f4781c = i2;
    }

    public void b(int i2) {
        this.f4782d = i2;
    }

    @Override // com.bytedance.sdk.openadsdk.b.d.b.c
    public void a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("total_duration", this.f4779a);
            jSONObject.put("buffers_time", this.f4780b);
            jSONObject.put("break_reason", this.f4781c);
            jSONObject.put("video_backup", this.f4782d);
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.l.e("FeedBreakModel", th.getMessage());
        }
    }
}
