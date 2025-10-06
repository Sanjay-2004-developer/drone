package com.bytedance.sdk.openadsdk.b.d.b;

import org.json.JSONObject;

/* compiled from: FeedPlayModel.java */
/* loaded from: classes2.dex */
public class h implements c {

    /* renamed from: a, reason: collision with root package name */
    private long f4790a;

    /* renamed from: b, reason: collision with root package name */
    private long f4791b;

    /* renamed from: c, reason: collision with root package name */
    private int f4792c;

    public void a(long j2) {
        this.f4790a = j2;
    }

    public void b(long j2) {
        this.f4791b = j2;
    }

    public void a(int i2) {
        this.f4792c = i2;
    }

    @Override // com.bytedance.sdk.openadsdk.b.d.b.c
    public void a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("video_start_duration", this.f4790a);
            jSONObject.put("video_cache_size", this.f4791b);
            jSONObject.put("is_auto_play", this.f4792c);
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.l.e("FeedPlayModel", th.getMessage());
        }
    }
}
