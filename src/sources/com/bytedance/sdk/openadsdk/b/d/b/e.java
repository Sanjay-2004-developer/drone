package com.bytedance.sdk.openadsdk.b.d.b;

import org.json.JSONObject;

/* compiled from: FeedContinueModel.java */
/* loaded from: classes2.dex */
public class e implements c {

    /* renamed from: a, reason: collision with root package name */
    private long f4783a;

    /* renamed from: b, reason: collision with root package name */
    private long f4784b;

    public void a(long j2) {
        this.f4783a = j2;
    }

    public void b(long j2) {
        this.f4784b = j2;
    }

    @Override // com.bytedance.sdk.openadsdk.b.d.b.c
    public void a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("buffers_time", this.f4783a);
            jSONObject.put("total_duration", this.f4784b);
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.l.e("FeedContinueModel", th.getMessage());
        }
    }
}
