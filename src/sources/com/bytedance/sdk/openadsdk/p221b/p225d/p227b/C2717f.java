package com.bytedance.sdk.openadsdk.p221b.p225d.p227b;

import com.bytedance.sdk.component.utils.C2528l;
import org.json.JSONObject;

/* compiled from: FeedOverModel.java */
/* renamed from: com.bytedance.sdk.openadsdk.b.d.b.f */
/* loaded from: classes2.dex */
public class C2717f implements InterfaceC2714c {

    /* renamed from: a */
    private long f9610a;

    /* renamed from: b */
    private long f9611b;

    /* renamed from: c */
    private int f9612c = 0;

    /* renamed from: a */
    public void m14323a(long j2) {
        this.f9610a = j2;
    }

    /* renamed from: b */
    public void m14324b(long j2) {
        this.f9611b = j2;
    }

    /* renamed from: a */
    public void m14322a(int i2) {
        this.f9612c = i2;
    }

    @Override // com.bytedance.sdk.openadsdk.p221b.p225d.p227b.InterfaceC2714c
    /* renamed from: a */
    public void mo14313a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("total_duration", this.f9610a);
            jSONObject.put("buffers_time", this.f9611b);
            jSONObject.put("video_backup", this.f9612c);
        } catch (Throwable th) {
            C2528l.m13490e("FeedOverModel", th.getMessage());
        }
    }
}
