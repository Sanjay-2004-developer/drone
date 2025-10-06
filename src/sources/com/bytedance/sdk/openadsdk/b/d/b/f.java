package com.bytedance.sdk.openadsdk.b.d.b;

import org.json.JSONObject;

/* compiled from: FeedOverModel.java */
/* loaded from: classes2.dex */
public class f implements c {

    /* renamed from: a, reason: collision with root package name */
    private long f4785a;

    /* renamed from: b, reason: collision with root package name */
    private long f4786b;

    /* renamed from: c, reason: collision with root package name */
    private int f4787c = 0;

    public void a(long j2) {
        this.f4785a = j2;
    }

    public void b(long j2) {
        this.f4786b = j2;
    }

    public void a(int i2) {
        this.f4787c = i2;
    }

    @Override // com.bytedance.sdk.openadsdk.b.d.b.c
    public void a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("total_duration", this.f4785a);
            jSONObject.put("buffers_time", this.f4786b);
            jSONObject.put("video_backup", this.f4787c);
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.l.e("FeedOverModel", th.getMessage());
        }
    }
}
